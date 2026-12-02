package chap13_clock;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Calendar;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

class Clock extends JLabel implements Runnable {
	private boolean mPause = false; 
	private boolean mStop = false; 
	
	private Thread mThread; 
	
	public Clock() {
		setHorizontalAlignment(JLabel.CENTER);
		setFont(new Font("Arial", Font.BOLD, 30));
		setText(makeCurrentTime());
	}
	
	public String makeCurrentTime() {
		Calendar c = Calendar.getInstance();
		int hour = c.get(Calendar.HOUR_OF_DAY);
		int minute = c.get(Calendar.MINUTE);
		int second = c.get(Calendar.SECOND);
		
		String result = String.valueOf(hour);
		result = result.concat(":");
		result = result.concat(String.valueOf(minute));
		result = result.concat(":");
		result = result.concat(String.valueOf(second));
		
		return result; 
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
				
				// 
				Thread.sleep(1000);
				setText(makeCurrentTime());
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public void start() {
		if (mThread == null) {
			mThread = new Thread(this, "clock thread");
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
	
	public void stop() {
		mStop = true; 
	}
}

public class Practice extends JFrame {
	private Clock clock = new Clock();
	private JPanel centerPanel = new JPanel();
	
	public Practice() {
		// TODO Auto-generated constructor stub
		super("20011705 jiseoplee");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(new BorderLayout());
		
		c.add(clock, BorderLayout.NORTH);
		
		JButton pauseBtn = new JButton("pause");
		JButton resumeBtn = new JButton("resume");
		JButton stopBtn = new JButton("stop");
		JButton restartBtn = new JButton("restart"); 
		
		centerPanel.add(pauseBtn);
		centerPanel.add(resumeBtn);
		centerPanel.add(stopBtn);
		centerPanel.add(restartBtn);
		
		c.add(centerPanel, BorderLayout.CENTER);
		
		pauseBtn.addActionListener(new MyActionListenerPause());
		resumeBtn.addActionListener(new MyActionListenerResume());
		stopBtn.addActionListener(new MyActionListenerStop());
		restartBtn.addActionListener(new MyActionListenerRestart());
		
		setSize(400, 300);
		setVisible(true);
		
		clock.start();
	}
	
	class MyActionListenerPause implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			clock.pause();
		}
	}
	
	class MyActionListenerResume implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			clock.resume();
		}
	}
	
	class MyActionListenerStop implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			clock.stop();
		}
	}
	
	class MyActionListenerRestart implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			Container c = getContentPane();
			c.remove(clock);
			
			clock = new Clock();
			c.add(clock, BorderLayout.NORTH);
			
			clock.start();
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Practice();
	}
}
