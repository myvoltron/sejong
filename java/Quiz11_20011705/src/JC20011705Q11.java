import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class ThreadDemo implements Runnable {

    private String mName;

    private Thread mThread;

    private boolean mStop = false;
    private boolean mPause = false;
    
	private JLabel timerLabel;

    public ThreadDemo(String name, JLabel mL) {
        mName = name;
        timerLabel = mL;
    }

    // !!이 코드가 제일 핵심!!
    @Override
    public void run() {
    	// n을 0으로 초기화하므로 Restart시 0부터 다시 시작. 
    	// n을 전역적으로 선언해서 값을 유지시킬 수 있긴하다.
    	int n = 0;
        try {
            while(!mStop) {
                synchronized(this) {
                    while(mPause) {
                        wait();
                    }
                }

                // TODO: insert your work code
    			timerLabel.setText(Integer.toString(n)); // ���대㉧ 媛��� ���대��� 異���
    			n++; 
    			
    			Thread.sleep(1000);
            }
        } catch(InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void start() {
        if(mThread == null) {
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

    public synchronized void resume() {
        mPause = false;
        notify();
    }
}

public class JC20011705Q11 extends JFrame {
	private JLabel timerLabel;
	private JButton btn, btn2, btn3, btn4;
	private ThreadDemo th2; 

	public JC20011705Q11() {
		setTitle("20011705 jiseoplee");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container c = getContentPane();
		c.setLayout(new FlowLayout());

		timerLabel = new JLabel();
		timerLabel.setFont(new Font("Gothic", Font.ITALIC, 80));
		c.add(timerLabel);
		
		th2 = new ThreadDemo("th2", timerLabel);

		btn = new JButton("kill Timer");
		btn2 = new JButton("Pause timer");
		btn3 = new JButton("Resume timer");
//		btn4 = new JButton("Restart");

		btn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				th2.stop();
				// Restart 기능 구현시 아래 2줄은 주석 처리해서 비활성화할 것.
				JButton btn = (JButton) e.getSource();
				btn.setEnabled(false); 
			}
		});
		btn2.addActionListener(new myActionListener2());
		btn3.addActionListener(new myActionListener3());
//		btn4.addActionListener(new myActionListener4());
		c.add(btn);
		c.add(btn2);
		c.add(btn3);
//		c.add(btn4);

		setSize(300, 300);
		setVisible(true);

		th2.start();
	}

	class myActionListener2 implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			th2.pause();
		}
	}
	
	class myActionListener3 implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			th2.resume();
		}
	}
	
	class myActionListener4 implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			th2 = new ThreadDemo("th2", timerLabel);
			th2.start();
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new JC20011705Q11();
	}

}
