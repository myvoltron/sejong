package chap13_06;

import java.awt.Container;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;

class ShakingThread extends JLabel implements Runnable {
	private String mName;
	
	private Thread mThread; 
	
	private boolean mStop = false;
	private boolean mPause = false; 
	
	public ShakingThread(String str) {
		super(str);
		mName = str; 
		
		setFont(new Font("Arial", Font.PLAIN, 20));
		setLocation(200, 200);
		setSize(100, 100);
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		try {
			while (!mStop) {
				synchronized (this) {
					while (mPause) {
						wait();
					}
				}
				
				Thread.sleep(200);
				
				int x = (int)(Math.random()*20 + 140);
				int y = (int)(Math.random()*20 + 140);
				setLocation(x, y);
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public void start() {
		if (mThread == null) {
			mThread = new Thread(this, mName);
			mThread.start();
		}
	}
	
	public void stop() {
		mStop = true; 
	}
	
	public void pause() {
		mPause = true; 
	}
	
	public void resume() {
		mPause = false; 
		notify();
	}
}

public class ShakingLabel extends JFrame {	
	public ShakingLabel() {
		super("진동하는 레이블 만들기");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane(); 
		c.setLayout(null);
		
		ShakingThread lb = new ShakingThread("진동 레이블");
		c.add(lb); 
		
		setSize(400, 400);
		setVisible(true);
		
		lb.start();
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new ShakingLabel();
	}

}
