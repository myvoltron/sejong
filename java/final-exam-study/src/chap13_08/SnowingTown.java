package chap13_08;

import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

// 스레드 클래스: 이제 눈송이에게 "움직여라"고 명령만 내립니다. (Controller 역할)
class ThreadDemo implements Runnable {
	private int parentWidth;
	private int parentHeight; 
	
    private Thread mThread;
    private boolean mStop = false;
    private boolean mPause = false;
    
    private SnowLabel[] snowLabels;

    public ThreadDemo(SnowLabel[] labels, int w, int h) {
        this.snowLabels = labels;
        parentWidth = w;
        parentHeight = h;
    }
 
    @Override
    public void run() {
        try {
            while(!mStop) {
                synchronized(this) {
                    while(mPause) {
                        wait();
                    }
                }
 
                // [리팩터링] 스레드는 타이밍만 관리하고,
                // 실제 움직임 계산은 눈송이 객체 자신에게 위임합니다. (Tell, Don't Ask)
                for (SnowLabel snow : snowLabels) {
                    snow.fall(parentWidth, parentHeight);
                }

                Thread.sleep(150); 
            }
        } catch(InterruptedException e) {
            e.printStackTrace();
        }
    }
 
    public synchronized void toggle() {
    	mPause = !mPause;
    	if (!mPause) {
    		notify();
    	}
    }
    
    public void start() {
        if(mThread == null) {
            mThread = new Thread(this);
            mThread.start();
        }
    }
}

// 눈송이 라벨: 자신의 위치와 움직임을 스스로 제어하는 '똑똑한 객체'로 변경
class SnowLabel extends JLabel {  
    public SnowLabel() {
        super("❉"); 
        setForeground(Color.WHITE);
        int size = 20;
        setFont(new Font("Arial", Font.BOLD, size));
        setSize(size, size); 
    }
    
    // [핵심] 이동 로직을 객체 내부로 캡슐화 (행동)
    public void fall(int boundaryWidth, int boundaryHeight) {
        Point p = getLocation();
        
        // 1. 아래로 떨어짐
        p.y += 5; 
        
        // 2. 좌우로 살짝 흔들림 (바람 효과)
        int drift = Math.random() > 0.5 ? 1 : -1;
        p.x += drift;

        // 3. 바닥에 닿으면 천장으로 리셋
        if (p.y > boundaryHeight) {
            p.y = -getHeight(); // 화면 위쪽 숨겨진 곳에서 시작
            p.x = (int)(Math.random() * boundaryWidth); // 랜덤한 X 위치
        }
        
        setLocation(p);
    }
}

class SnowPanel extends JPanel {
    private final int SNOW_COUNT = 50;
    private SnowLabel[] snowLabels = new SnowLabel[SNOW_COUNT];
    private ThreadDemo snowThread;
    
    public SnowPanel(int width, int height) {
        setLayout(null);
        setOpaque(false); 
        
        for (int i=0; i<SNOW_COUNT; i++) {
            snowLabels[i] = new SnowLabel();
            
            // 초기 위치 랜덤 설정
            int x = (int)(Math.random() * width);
            int y = (int)(Math.random() * height);
            
            snowLabels[i].setLocation(x, y);
            add(snowLabels[i]); 
        }
        
        snowThread = new ThreadDemo(snowLabels, width, height);
        snowThread.start();
        
        addMouseListener(new MouseAdapter() {
        	@Override
            public void mouseClicked(MouseEvent e) {
                snowThread.toggle();
            }
        });
    }
}

public class SnowingTown extends JFrame {
	private final int FRAME_WIDTH = 500;
	private final int FRAME_HEIGHT = 420;
    private JLabel backgroundLabel; 

    public SnowingTown() {
        super("눈 내리는 샤갈의 마을");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        
        ImageIcon backImage = loadResizedImage("images/happy_town.jpg", 500, 420);
        backgroundLabel = new JLabel(backImage);
        
        backgroundLabel.setLayout(new BorderLayout());
        setContentPane(backgroundLabel); 
        
        add(new SnowPanel(FRAME_WIDTH, FRAME_HEIGHT));
        
        setVisible(true);
    }
    
    private ImageIcon loadResizedImage(String path, int w, int h) {
        ImageIcon original = new ImageIcon(path);
        Image img = original.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }
    
    public static void main(String[] args) {
        new SnowingTown();
    }
}