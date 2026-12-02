package chap13_10;

import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class BubbleLabel extends JLabel {
	public BubbleLabel(ImageIcon bubbleImage) {
		super(bubbleImage);
		setSize(30, 30);
	}
	
	public void up() {
		Point p = getLocation();
		p.y -= 5;
		setLocation(p);
	}
}

class BubbleThread implements Runnable {
	private Thread mThread;
    private boolean mStop = false;
    private boolean mPause = false; // 일시정지 상태 변수
    
    private BubbleLabel bubble;

    public BubbleThread(BubbleLabel b) {
    	bubble = b;
    }
 
    @Override
    public void run() {
        try {
            while(!mStop) {
                // 일시정지 로직: mPause가 true이면 wait() 상태로 대기
                synchronized(this) {
                    while(mPause) {
                        wait();
                    }
                }
 
                bubble.up();
                
                // 화면 위로 벗어나면 제거
        		if (bubble.getY() + bubble.getHeight() < 0) {
        			Container p = bubble.getParent();
        			if (p != null) {
        				p.remove(bubble);
        				p.repaint(); // 잔상 제거를 위해 repaint 호출 권장
        			}
        			// System.out.println("제거됨!!"); // 디버깅용 출력 주석 처리
        			break; // 루프 탈출 -> 스레드 종료
        		}
                Thread.sleep(200); 
            }
        } catch(InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    public synchronized void pause() {
        mPause = true;
    }

    public synchronized void resume() {
        mPause = false;
        notify(); // 대기 중인 스레드를 깨움
    }
    
    public void start() {
        if(mThread == null) {
            mThread = new Thread(this);
            mThread.start();
        }
    }
} 

public class BubbleGame extends JFrame {
	ImageIcon bubbleImage; 
	MyMouseListener mouseListener = new MyMouseListener();
	MyKeyListener keyListener = new MyKeyListener();
	
	Vector<BubbleThread> vb = new Vector<BubbleThread>();
	
	public BubbleGame() {
		super("버블 게임");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        setSize(400, 400);
        
        Container c = this.getContentPane();
        c.setLayout(null);
        
        // 리스너 등록
        c.addMouseListener(mouseListener);
        c.addKeyListener(keyListener);
        
        c.setFocusable(true);
        c.requestFocus();
        
        bubbleImage = loadResizedImage("images/bubble_asset.png", 30, 30);
        
        setVisible(true);
        
        // setVisible 이후에 포커스를 다시 요청하는 것이 안전함
        c.requestFocus();
    }
	
	class MyMouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			BubbleLabel bl = new BubbleLabel(bubbleImage);
			getContentPane().add(bl); // 명시적으로 contentPane에 추가
			bl.setVisible(true);
			bl.setLocation(e.getPoint());
			
			BubbleThread th = new BubbleThread(bl);
			vb.add(th); // 벡터에 스레드 저장
			th.start();
			
			// 마우스 클릭 후에도 키 입력을 계속 받기 위해 포커스 유지
			getContentPane().requestFocus();
		}
	}
	
	class MyKeyListener extends KeyAdapter {
		@Override
		public void keyTyped(KeyEvent e) {
			char key = e.getKeyChar();
			
			// 's' 키 입력 시 모든 스레드 일시정지
			if (key == 's') {
				for (BubbleThread th : vb) {
					th.pause();
				}
			} 
			// 'r' 키 입력 시 모든 스레드 재개
			else if (key == 'r') {
				for (BubbleThread th : vb) {
					th.resume();
				}
			}
		}
	}
	
    private ImageIcon loadResizedImage(String path, int w, int h) {
        ImageIcon original = new ImageIcon(path);
        Image img = original.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    public static void main(String[] args) {
    	new BubbleGame();
    }
}