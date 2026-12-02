package chap13_05;

import java.awt.*;
import java.util.*;
import javax.swing.*;

public class DigitalClockThread extends JFrame {
	public DigitalClockThread() {
		super("디지털 시계 만들기");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(new FlowLayout());
		
		ClockLabel lb = new ClockLabel(); 
		c.add(lb);
		
		setSize(300, 200);
		setVisible(true);
		
		Thread th = new Thread(lb);
		th.start();
	}
	
	class ClockLabel extends JLabel implements Runnable {
		public ClockLabel() {
			setText(makeClockText());
			setFont(new Font("Gothic", Font.ITALIC, 50));
		}
		
		public String makeClockText() {
			Calendar c = Calendar.getInstance();
			int hour = c.get(Calendar.HOUR_OF_DAY);
			int minute = c.get(Calendar.MINUTE);
			int second = c.get(Calendar.SECOND);
			
			String clockText = Integer.toString(hour);
			clockText = clockText.concat(":");
			clockText = clockText.concat(Integer.toString(minute));
			clockText = clockText.concat(":");
			clockText = clockText.concat(Integer.toString(second));
			
			return clockText;
		}

		@Override
		public void run() {
			// TODO Auto-generated method stub
			while (true) {
				try {
					Thread.sleep(1000);
					setText(makeClockText());
				} catch (InterruptedException e) {
					// TODO: handle exception
					return;
				}
			}
		}
 	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new DigitalClockThread();
	}

}
