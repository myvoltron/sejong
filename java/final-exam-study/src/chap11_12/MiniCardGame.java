package chap11_12;

import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

// ---------------------------------------------------------
// [Model] 데이터 클래스 (순수 데이터)
// ---------------------------------------------------------
class Player {
    private String name;
    private int score = 0;
    
    public Player(String name) {
        this.name = name;
    }
    
    public String getName() { return name; }
    public int getScore() { return score; }
    public void addScore(int points) { this.score += points; }
    public void resetScore() { this.score = 0; }
}

// ---------------------------------------------------------
// [View] 카드 라벨 (화면 표시 담당)
// ---------------------------------------------------------
class CardLabel extends JLabel {
    private int number; 
    private boolean isFaceUp = false;
    private ImageIcon backImage;

    public CardLabel(ImageIcon backImage) {
        this.backImage = backImage;
        setOpaque(true); 
        setText("");
        setFont(new Font("Arial", Font.BOLD, 32));
        setHorizontalAlignment(JLabel.CENTER);
        setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        
        showBack(); // 초기 상태: 뒷면
    }
    
    public void showFront() {
        isFaceUp = true;
        setIcon(null);
        setText(String.valueOf(number));
        setBackground(Color.GREEN);
    }
    
    public void showBack() {
        isFaceUp = false;
        setText("");
        setIcon(backImage);
        setBackground(Color.WHITE);
    }
    
    public void hideCard() {
        setVisible(false);
    }

    public boolean isFaceUp() { return isFaceUp; }
    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }
}

// ---------------------------------------------------------
// [Controller] 게임 로직 담당 (뇌)
// ---------------------------------------------------------
class GameController {
    // 상수 정의
    private static final int NUM_PAIRS = 6;
    private static final int NUM_CARDS = 12;

    // 게임 데이터 및 UI 참조
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    
    private ScorePanel scorePanel; // 점수판 제어용
    private CardPanel cardPanel;   // 카드판 제어용
    private JLabel winnerLabel;    // 결과 메시지용
    
    // 게임 상태 변수
    private int clickCount = 0;
    private CardLabel firstCard;
    private int matchedPairsCount = 0;
    
    private ArrayList<Integer> numbers = new ArrayList<>();

    public GameController(Player p1, Player p2) {
        this.player1 = p1;
        this.player2 = p2;
        
        // 숫자 데이터 준비
        for (int i = 1; i <= NUM_PAIRS; i++) {
            numbers.add(i);
            numbers.add(i);
        }
    }
    
    // UI 패널들과 연결 (초기화 후 호출)
    public void setViews(ScorePanel scorePanel, CardPanel cardPanel, JLabel winnerLabel) {
        this.scorePanel = scorePanel;
        this.cardPanel = cardPanel;
        this.winnerLabel = winnerLabel;
    }

    public void startGame() {
        // 데이터 초기화
        player1.resetScore();
        player2.resetScore();
        currentPlayer = player1;
        
        clickCount = 0;
        matchedPairsCount = 0;
        firstCard = null;
        
        // UI 초기화
        scorePanel.updateScores(0, 0);
        scorePanel.updateTurn(true);
        
        // 카드 섞기
        cardPanel.shuffleAndDeal(numbers);
    }

    // ★ 핵심 로직: 카드가 클릭되었을 때 수행할 일
    public void handleCardClick(CardLabel clickedCard) {
        // 게임 종료 시 무시
        if (matchedPairsCount >= NUM_PAIRS) return;
        
        // 이미 뒤집힌 카드나 중복 클릭 무시
        if (clickedCard.isFaceUp() || clickedCard == firstCard) return;

        // 1. 첫 번째 카드
        if (clickCount == 0) {
            firstCard = clickedCard;
            firstCard.showFront();
            clickCount = 1;
        } 
        // 2. 두 번째 카드
        else if (clickCount == 1) {
            if (firstCard.getNumber() == clickedCard.getNumber()) {
                // 짝이 맞음
                firstCard.hideCard();
                clickedCard.hideCard();
                
                currentPlayer.addScore(1);
                matchedPairsCount++;
                
                scorePanel.updateScores(player1.getScore(), player2.getScore());
                
                if (matchedPairsCount >= NUM_PAIRS) {
                    showWinner();
                    startGame();
                    return;
                }
            } else {
                // 짝이 안 맞음
                scorePanel.setLastChoice(String.valueOf(clickedCard.getNumber()));
                firstCard.showBack(); 
            }
            
            // 상태 리셋
            firstCard = null;
            clickCount = 0;
            
            changeTurn();
        }
    }
    
    private void changeTurn() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
        scorePanel.updateTurn(currentPlayer == player1);
    }
    
    private void showWinner() {
        String msg;
        if (player1.getScore() > player2.getScore()) msg = "승자: " + player1.getName();
        else if (player2.getScore() > player1.getScore()) msg = "승자: " + player2.getName();
        else msg = "비겼습니다!";
        
        winnerLabel.setText(msg);
    }
}

// ---------------------------------------------------------
// [View] 카드 패널 (Controller를 알고 있음)
// ---------------------------------------------------------
class CardPanel extends JPanel {
    private CardLabel[] cardLabels = new CardLabel[12];
    private GameController controller; // 컨트롤러 참조

    public CardPanel(ImageIcon backImage) {
        // [수정] GridBagLayout을 사용하여 내부 패널을 중앙 정렬
        setLayout(new GridBagLayout());
        setBackground(Color.LIGHT_GRAY);
        setOpaque(true);
        
        // [추가] 실제 카드를 담을 내부 그리드 패널
        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(4, 3, 5, 5));
        gridPanel.setBackground(Color.white); // 배경색 일치
        
        // 리스너 미리 생성 (컨트롤러에게 전달 역할)
        MouseAdapter listener = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (controller != null) {
                    CardLabel clickedCard = (CardLabel) e.getSource();
                    controller.handleCardClick(clickedCard);
                }
            }
        };
        
        for (int i = 0; i < 12; i++) {
            cardLabels[i] = new CardLabel(backImage);
            cardLabels[i].addMouseListener(listener);
            gridPanel.add(cardLabels[i]); // [수정] gridPanel에 추가
        }
        
        add(gridPanel); // [수정] CardPanel에 gridPanel 추가 (중앙 정렬됨)
    }
    
    // 컨트롤러 연결 메서드
    public void setController(GameController controller) {
        this.controller = controller;
    }
    
    public void shuffleAndDeal(ArrayList<Integer> numbers) {
        Collections.shuffle(numbers);
        for (int i = 0; i < 12; i++) {
            cardLabels[i].setNumber(numbers.get(i));
            cardLabels[i].showBack();
            cardLabels[i].setVisible(true);
        }
    }
}

// ---------------------------------------------------------
// [View] 점수 패널
// ---------------------------------------------------------
class ScorePanel extends JPanel {
    private PlayerPanel p1Panel;
    private PlayerPanel p2Panel;
    private JLabel lastChoiceLabel; 

    public ScorePanel(String p1Name, String p2Name) {
        setBackground(Color.YELLOW);
        setOpaque(true);
        setLayout(new FlowLayout(FlowLayout.LEFT, 50, 0));
        
        p1Panel = new PlayerPanel(p1Name);
        p2Panel = new PlayerPanel(p2Name);
        
        JPanel lastPanel = new JPanel();
        lastPanel.setBackground(Color.YELLOW);
        lastPanel.add(new JLabel("마지막"));
        lastChoiceLabel = new JLabel("");
        lastPanel.add(lastChoiceLabel);
        
        add(p1Panel);
        add(p2Panel);
        add(lastPanel);
    }
    
    public void updateScores(int s1, int s2) {
        p1Panel.setScore(s1);
        p2Panel.setScore(s2);
    }
    
    public void updateTurn(boolean isP1Turn) {
        p1Panel.setHighlight(isP1Turn);
        p2Panel.setHighlight(!isP1Turn);
    }
    
    public void setLastChoice(String text) {
        lastChoiceLabel.setText(text);
    }

    private class PlayerPanel extends JPanel {
        private JLabel nameLabel;
        private JLabel scoreLabel;

        public PlayerPanel(String name) {
            setBackground(Color.YELLOW);
            nameLabel = new JLabel(name);
            scoreLabel = new JLabel("0");
            add(nameLabel);
            add(scoreLabel);
        }

        public void setScore(int s) { scoreLabel.setText(String.valueOf(s)); }
        public void setHighlight(boolean active) {
            nameLabel.setForeground(active ? Color.RED : Color.BLACK);
        }
    }
}

// ---------------------------------------------------------
// [Main] 메인 프레임 (조립 담당)
// ---------------------------------------------------------
public class MiniCardGame extends JFrame {
    
    public MiniCardGame() {
        super("카드 찾기 게임");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 420);
        
        // 1. 리소스 준비
        ImageIcon backImage = loadResizedImage("images/playing-card-back.jpg", 70, 80);
        
        // 2. Model 생성
        Player p1 = new Player("황기태");
        Player p2 = new Player("이재문");
        
        // 3. View 컴포넌트 생성
        JLabel winnerLabel = new JLabel("");
        JPanel northPanel = new JPanel();
        northPanel.setBackground(Color.YELLOW);
        northPanel.add(new JLabel("2장의 동일 번호 카드 찾기 "));
        northPanel.add(winnerLabel);
        
        // 카드 패널과 점수 패널 생성
        CardPanel cardPanel = new CardPanel(backImage);
        ScorePanel scorePanel = new ScorePanel(p1.getName(), p2.getName());
        
        // 4. Controller 생성 및 연결 (조립)
        GameController controller = new GameController(p1, p2);
        controller.setViews(scorePanel, cardPanel, winnerLabel); // 컨트롤러에게 View를 알려줌
        cardPanel.setController(controller); // CardPanel에게 컨트롤러를 알려줌 (클릭 시 호출용)
        
        // 5. 프레임에 배치
        Container c = getContentPane();
        c.add(northPanel, BorderLayout.NORTH);
        c.add(cardPanel, BorderLayout.CENTER);
        c.add(scorePanel, BorderLayout.SOUTH);
        
        setVisible(true);
        
        // 6. 게임 시작
        controller.startGame();
    }
    
    private ImageIcon loadResizedImage(String path, int w, int h) {
        ImageIcon original = new ImageIcon(path);
        if (original.getIconWidth() == -1) return new ImageIcon();
        Image img = original.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    public static void main(String[] args) {
        new MiniCardGame();
    }
}