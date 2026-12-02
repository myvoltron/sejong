package AM01;

import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class WordLabel extends JLabel {
    private boolean isClicked = false; 
    
    public WordLabel() {
        super(""); // 빈 문자열로 초기화
        setFont(new Font("Gothic", Font.PLAIN, 15));
    }
    
    // 크기를 자동으로 맞춤
    @Override
    public void setText(String text) {
        super.setText(text);
        setSize(getPreferredSize());
    }
    
    // 게임 재시작시 상태 초기화
    public void resetState() {
        isClicked = false;
        setForeground(Color.BLACK); // 기본 색상
        setVisible(true); // 다시 보이게 설정
    }
    
    public void click() {
        isClicked = true; 
        setForeground(Color.LIGHT_GRAY);
    }
    
    public boolean clicked() {
        return isClicked;
    }
}

public class JCAM20011705E1 extends JFrame {
    private String [] sentences = {
            "I am visiting my grandparents this weekend",
            "We bought many new clothes yesterday",
            "She always studies hard for good grades",
            "Do you remember the last restaurant name?",
            "We must discuss the new proposal details",
            "Tomorrow's weather will be sunny and warm",
            "He forgot his wallet and bought nothing",
            "Ask me if you have any questions",
            "Chores took almost an hour this morning",
            "Where is the nearest subway station?"
    };
    
    private final int MAX_LABELS = 20;
    
    private CenterPanel centerPanel;
    private WordLabel[] labelPool; 
    private JLabel resultLabel = new JLabel("");
    
    private String correctSentence;
    private int currentWordCount = 0; 
    private Vector<String> resultVector = new Vector<String>(); 
    
    public JCAM20011705E1() {
        super("문장 완성 게임");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        setSize(500, 350);
        Container c = getContentPane();
        
        centerPanel = new CenterPanel();
       
        labelPool = new WordLabel[MAX_LABELS];
        WordLabelMouseListener listener = new WordLabelMouseListener();
        
        for(int i=0; i<MAX_LABELS; i++) {
            labelPool[i] = new WordLabel(); 
            labelPool[i].addMouseListener(listener);
            labelPool[i].setVisible(false);
            centerPanel.add(labelPool[i]); 
        }
        
        c.add(new NorthPanel(), BorderLayout.NORTH);
        c.add(centerPanel, BorderLayout.CENTER);
        c.add(new SouthPanel(), BorderLayout.SOUTH);
        
        setVisible(true);
    }
    
    class NorthPanel extends JPanel {
        private JButton newTextButton = new JButton("New Text");
        
        public NorthPanel() {
            setBackground(Color.LIGHT_GRAY);
            setOpaque(true);
            add(new JLabel("단어 조합 게임! 순서대로 단어를 클릭하세요~~~"));
            newTextButton.addActionListener(new NewTextAction());
            add(newTextButton);
        }
    }
    
    class NewTextAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int randomIndex = (int)(Math.random()*sentences.length);
            correctSentence = sentences[randomIndex];
            String words[] = correctSentence.split(" ");
            currentWordCount = words.length; 
            
            resultVector.clear(); 
            resultLabel.setText("");

            // 기존 라벨 재활용
            for (int i=0; i<MAX_LABELS; i++) {
                if (i < words.length) {
                    WordLabel wl = labelPool[i];
                    
                    wl.setText(words[i]); 
                    wl.resetState(); 
                    
                    // 랜덤 위치 배치
                    int pWidth = centerPanel.getWidth();
                    int pHeight = centerPanel.getHeight();

                    int x = (int)(Math.random() * (pWidth - wl.getWidth()));
                    int y = (int)(Math.random() * (pHeight - wl.getHeight()));
                    
                    if (x < 0) x = 0;
                    if (y < 0) y = 0;
                    
                    wl.setLocation(x, y);
                } else {
                    labelPool[i].setVisible(false);
                }
            }
        }
    }
    
    class WordLabelMouseListener extends MouseAdapter {
        @Override
        public void mousePressed(MouseEvent e) {
            WordLabel wl = (WordLabel)e.getSource();
            
            if (!wl.clicked() && wl.isVisible()) {
                wl.click();
                resultVector.add(wl.getText()); 
                resultLabel.setText(String.join(" ", resultVector));
                
                if (resultVector.size() == currentWordCount) {
                    String userSentence = String.join(" ", resultVector);
                    if (userSentence.equals(correctSentence)) {
                        resultLabel.setText(resultLabel.getText() + " >> 성공!");
                    } else {
                        resultLabel.setText(resultLabel.getText() + " >> 실패!");
                    }
                }
            }
        }
    }
    
    class CenterPanel extends JPanel {
        public CenterPanel() {
            setLayout(null);
        }
    }
    
    class SouthPanel extends JPanel {
        public SouthPanel() {
            setBackground(Color.yellow);
            setOpaque(true);
            add(new JLabel(">>"));
            add(resultLabel);
        }
    }
    
    public static void main(String[] args) {
        new JCAM20011705E1();
    }
}