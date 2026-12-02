package chap13_08;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Vector;

import javax.swing.JFrame;
import javax.swing.JLabel;

class Snow extends JLabel implements Runnable {
	final private int FALL_UNIT = 5;
	final private int FALL_TIMER_UNIT = 200; // ms
	
	private boolean mStop = false; 
	private boolean mPause = false; 
	
	private Thread mThread; 
	
	public Snow() {
		// TODO Auto-generated constructor stub
		super("*");
		setFont(new Font("Arial", Font.BOLD, 20));
		setSize(20, 20);
		setForeground(Color.WHITE);
	}
	
	private void fall() {
		Point p = getLocation();
		p.y += FALL_UNIT; 
		
		if (p.y >= getParent().getHeight()) {
			p.y = 0;
		}
		
		setLocation(p);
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
				
				Thread.sleep(FALL_TIMER_UNIT);
				fall();
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
	}
	
	public void start() {
		if (mThread == null) {
			mThread = new Thread(this, "thread");
			mThread.start();
		}
	}
	
	public void pause() {
		mPause = true; 
	}
	
	synchronized public void resume() {
		mPause = false; 
		notify();
	}
}

public class Practice extends JFrame {
	final private int MAX_SNOW = 50;
	private Vector<Snow> snows = new Vector<Snow>();
	
	public Practice() {
		// TODO Auto-generated constructor stub
		super("20011705 jiseoplee");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(null);
		
		setSize(300, 300);
		setVisible(true);
		
		c.addMouseListener(new MyMouseListener());
		
		for (int i=0; i<MAX_SNOW; i++) {
			Snow s = new Snow(); 
			snows.add(s);
			c.add(s);
			
			int x = (int)(Math.random() * (c.getWidth() - s.getWidth()));
			int y = (int)(Math.random() * (c.getHeight() - s.getHeight()));
			s.setLocation(x, y);
			
//			System.out.println(s.getLocation());
		}
		
		for (int i=0; i<snows.size(); i++) {
			snows.get(i).start();
		}
	}
	
	class MyMouseListener extends MouseAdapter {
		private boolean isPaused = false; 
		
		@Override
		public void mouseClicked(MouseEvent e) {
			if (!isPaused) {
				// 안 멈춘 상태 -> 멈추도록
				for (int i=0; i<snows.size(); i++) {
					snows.get(i).pause();
				}
			} else {
				for (int i=0; i<snows.size(); i++) {
					snows.get(i).resume();
				}
			}
			isPaused = !isPaused;
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Practice();
	}
}
