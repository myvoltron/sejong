package Quiz12;

import java.awt.Color;
import java.awt.Container;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

class MyLabel extends JLabel {
	private int barSize = 0; // 현재 그려져야할 바의 크기
	private int maxBarSize; // 바의 최대 크

	public MyLabel(int maxBarSize) {
		this.maxBarSize = maxBarSize;
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.setColor(Color.MAGENTA);
		int width = (int) (((double) (this.getWidth())) / maxBarSize * barSize);
		if (width == 0)
			return; // 크기가 0이기 때문에 바를 그릴 필요 없음
		g.fillRect(0, 0, width, this.getHeight());
	}

	synchronized public void fill() {
		if (barSize >= maxBarSize) {
			try {
				wait();
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		
		barSize += 1;
		repaint();
		notify();
	}

	synchronized public void consume() {
		if (barSize <= 0) {
			try {
				wait();
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		
		barSize -= 1;
		repaint();
		notify();
	}
}

class FillingTimerThread implements Runnable {
	private boolean mPause = false;
	private boolean mStop = false;
	
	private Thread mThread;
	
	private MyLabel lb; 
	
	public FillingTimerThread(MyLabel lb) {
		// TODO Auto-generated constructor stub
		this.lb = lb; 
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
				lb.fill();
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	} 
	
	public void start() {
		if (mThread == null) {
			mThread = new Thread(this, "filling thread");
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
	private MyLabel bar = new MyLabel(100);
	private JButton pauseBtn = new JButton("pause");
	private JButton resumeBtn = new JButton("resume");
	private JButton stopBtn = new JButton("stop");
	
	public Practice() {
		// TODO Auto-generated constructor stub
		super("20011705 jiseoplee");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(null);
		bar.setBackground(Color.ORANGE);
		bar.setOpaque(true);
		bar.setLocation(20, 50);
		bar.setSize(300, 20); // 300x20 크기의 바
		c.add(bar);

		pauseBtn.setLocation(20, 80);
		pauseBtn.setSize(80, 30);
		resumeBtn.setLocation(120, 80);
		resumeBtn.setSize(80, 30);
		stopBtn.setLocation(220, 80);
		stopBtn.setSize(70, 30);

		c.add(pauseBtn);
		c.add(resumeBtn);
		c.add(stopBtn);
		
		FillingTimerThread th = new FillingTimerThread(bar);
		th.start();
		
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
		
		stopBtn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				th.stop();
			}
		});

		setSize(350, 200);
		setVisible(true);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Practice();
	}
}
