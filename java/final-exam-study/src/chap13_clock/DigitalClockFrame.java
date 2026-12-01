package chap13_clock;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Calendar;

class MyLabel extends JLabel implements Runnable {
	private Thread timerThread = null;
	public MyLabel() {
		setText(makeClockText());
		setFont(new Font("TimesRoman", Font.ITALIC, 50));
		setHorizontalAlignment(JLabel.CENTER);
		timerThread = new Thread(MyLabel.this);
		timerThread.start();
	}
	
	public String makeClockText() {
		Calendar c = Calendar.getInstance(); // 현재 시간을 가진 캘린더 객체 생성
		int hour = c.get(Calendar.HOUR_OF_DAY); // 현재 시간
		int min = c.get(Calendar.MINUTE); // 현재 분
		int second = c.get(Calendar.SECOND); // 현재 초
		
		// 시:분:초로 구성되는 문자열 만들기
		String clockText = Integer.toString(hour);
		clockText = clockText.concat(":");
		clockText = clockText.concat(Integer.toString(min));
		clockText = clockText.concat(":");
		clockText = clockText.concat(Integer.toString(second));
		
		return clockText;
	}
	
	@Override
	public void run() {
		while(true) {
			try {
				// 1초 간격으로 시간 문자열을 만들어  JLabel에 텍스트로 출력
				Thread.sleep(1000);
				setText(makeClockText());
			}
			catch(InterruptedException e){return;}
		}
	}
}

class MyLabel2 extends JLabel implements Runnable {
	 
    private String mName;
 
    private Thread mThread;
 
    private boolean mStop = false;
    private boolean mPause = false;
 
	private JLabel timerLabel; // 타이머 값이 출력된 레이블

    public MyLabel2(String name) {
        mName = name;
		//this.timerLabel = timerLabel;
        setFont(new Font("TimesRoman", Font.ITALIC, 50));
		setHorizontalAlignment(JLabel.CENTER);
		//mThread = new Thread(this, mName);
		mThread = new Thread(this);
        mThread.start();
    }
 
    public String makeClockText() {
		Calendar c = Calendar.getInstance(); // 현재 시간을 가진 캘린더 객체 생성
		int hour = c.get(Calendar.HOUR_OF_DAY); // 현재 시간
		int min = c.get(Calendar.MINUTE); // 현재 분
		int second = c.get(Calendar.SECOND); // 현재 초
		
		// 시:분:초로 구성되는 문자열 만들기
		String clockText = Integer.toString(hour);
		clockText = clockText.concat(":");
		clockText = clockText.concat(Integer.toString(min));
		clockText = clockText.concat(":");
		clockText = clockText.concat(Integer.toString(second));
		
		return clockText;
	}
    
    @Override
    public void run() {
		// int n=0; // 타이머 카운트 값

        try {
            while(!mStop) {
                synchronized(this) {
                    while(mPause) {
                        wait();
                    }
                }
 
                // TODO: insert your work code
	    			//timerLabel.setText(Integer.toString(n)); // 타이머 값을 레이블에 출력
	    			//n++; // 카운트 증가
	    			try {
	    				Thread.sleep(1000); // 1초동안 잠을 잔다.
	    				setText(makeClockText()); // 시분초 시간을 표시한다
	    			}
	    			catch(InterruptedException e) {
	    				return; // 예외가 발생하면 스레드 종료
	    			}
            }
        } catch(InterruptedException e) {
            e.printStackTrace();
        }
    }
 
    public void start() {
        if(mThread == null) {
            //mThread = new Thread(this, mName);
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
 
    public synchronized void resume() {
        mPause = false;
        notify();
    }
}

public class DigitalClockFrame extends JFrame {
	private MyLabel clock1;
	private MyLabel2 clock2;
	private JPanel jP1 = new JPanel();
	private JButton pauseB, resumeB, stopB, restartB;
	private Container c;
	
	public DigitalClockFrame() {
		setTitle("디지탈 시계 만들기");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		c = getContentPane();
		//c.setLayout(new FlowLayout());
		
		clock1 = new MyLabel();
		clock2 = new MyLabel2("clock2");
		
		c.add(clock1,BorderLayout.NORTH); // 컨텐트팬의 CENTER에 붙임
		c.add(clock2,BorderLayout.SOUTH);
		
		pauseB = new JButton("pause");
		resumeB = new JButton("resume");
		stopB = new JButton("stop");
		restartB = new JButton("restart");
		
		pauseB.addActionListener(new MyActionListenerPause());
		resumeB.addActionListener(new MyActionListenerResume());
		stopB.addActionListener(new MyActionListenerStop());
		restartB.addActionListener(new MyActionListenerRestart());
		
		jP1.add(pauseB);
		jP1.add(resumeB);
		jP1.add(stopB);
		jP1.add(restartB);
		
		c.add(jP1,BorderLayout.CENTER);
		
		setSize(400,300);
		setVisible(true);
		
		//clock2.start();
	}
	
	void removeComponent (String position) {
		  BorderLayout layout = (BorderLayout) c.getLayout();
			Component toRemove = layout.getLayoutComponent(position);

          if (toRemove != null) {
              c.remove(toRemove);
              c.revalidate();
              c.repaint();
              //System.out.println("Center component removed.");
          }
	}
	
	class MyActionListenerPause implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			clock2.pause();
		}
	}
	
	class MyActionListenerResume implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			clock2.resume();
		}
	}
	
	class MyActionListenerStop implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			clock2.stop();
		}
	}
	
	class MyActionListenerRestart implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			
            /*
			BorderLayout layout = (BorderLayout) c.getLayout();
			Component toRemove = layout.getLayoutComponent(BorderLayout.SOUTH);

            if (toRemove != null) {
                c.remove(toRemove);
                c.revalidate();
                c.repaint();
                //System.out.println("Center component removed.");
            }
            */
			removeComponent(BorderLayout.SOUTH);
			
            //clock2.stop();
			//clock2.start();
			clock2 = new MyLabel2("clock2");
			c.add(clock2,BorderLayout.SOUTH);
		}
	}
	
	public static void main(String [] args) {
		new DigitalClockFrame();
	}
} 
