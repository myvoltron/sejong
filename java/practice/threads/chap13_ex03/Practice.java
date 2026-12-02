package chap13_ex03;

import java.awt.Color;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JFrame;
import javax.swing.JLabel;

class FlickeringLabel extends JLabel implements Runnable {
	private String mName; 
	
	private boolean mStop = false;
	private boolean mPause = false; 
	
	private Thread mThread; 
	
	private boolean isGreen = true;
	
	public FlickeringLabel(String name) {
		// TODO Auto-generated constructor stub
		super(name); 
		mName = name; 
		
		setBackground(Color.GREEN);
		setOpaque(true);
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
				
				Thread.sleep(500);
				
				if (isGreen) {
					setBackground(Color.YELLOW);
					isGreen = false; 
				} else {
					setBackground(Color.GREEN);
					isGreen = true;
				}
				
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public void start() {
		if (mThread == null) {
			mThread = new Thread(this); 
			mThread.start();
		}
	}
	
	public void stop() {
		mStop = true; 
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
	private FlickeringLabel lb1 = new FlickeringLabel("깜박");
	private JLabel lb2 = new JLabel("안깜박");
	private FlickeringLabel lb3 = new FlickeringLabel("여기도 깜박");
	
	private boolean isPaused = false; 
	
	public Practice() {
		// TODO Auto-generated constructor stub
		super("20011705 jiseoplee");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(new FlowLayout());
		
		c.add(lb1);
		c.add(lb2);
		c.add(lb3);
		
		setSize(300, 200);
		setVisible(true);
		
		MyMouseListener listener = new MyMouseListener();
		c.addMouseListener(listener);
		
		lb1.start();
		lb3.start();
	}
	
	class MyMouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			if (!isPaused) {
				lb1.pause();
				lb3.pause();
			} else {
				lb1.resume();
				lb3.resume();
			}
			isPaused = !isPaused;
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Practice();
	}

}
