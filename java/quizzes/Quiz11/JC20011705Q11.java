package Quiz11;

import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

class ThreadDemo implements Runnable {
    private String mName;
 
    private Thread mThread;
 
    private boolean mStop = false;
    private boolean mPause = false;
    
    private JLabel lb;
 
    public ThreadDemo(String name, JLabel label) {
        mName = name;
        lb = label;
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
 
                // TODO: insert your work code
                Thread.sleep(1000);
                int timer = Integer.valueOf(lb.getText());
                lb.setText(String.valueOf(timer + 1));
                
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
	private JLabel lb = new JLabel("0");
	private JButton killBtn = new JButton("Kill Timer");
	private JButton pauseBtn = new JButton("Pause Timer");
	private JButton resumeBtn = new JButton("Resume Timer");
	private JButton restartBtn = new JButton("Restart Timer");
	private ThreadDemo th = new ThreadDemo("thread", lb);
	
	public JC20011705Q11() {
		super("20011705 jiseoplee");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(new FlowLayout());
		
		lb.setFont(new Font("Gothic", Font.ITALIC, 80));
		c.add(lb); 
		c.add(killBtn);
		c.add(pauseBtn);
		c.add(resumeBtn);
		c.add(restartBtn);
		
		setSize(350, 300);
		setVisible(true);
		
		killBtn.addActionListener(new ActionListener() {	
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				th.stop();
			}
		});
		pauseBtn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				th.pause();
			}
		});
		resumeBtn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				th.resume();
			}
		});
		restartBtn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				th = new ThreadDemo("thread", lb);
				th.start();
			}
		});
		
		th.start();
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new JC20011705Q11();
	}

}
