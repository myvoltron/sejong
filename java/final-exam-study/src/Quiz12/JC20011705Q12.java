package Quiz12;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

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
		if (barSize == maxBarSize) {
			try {
				wait(); // 바의 크기가 최대이면, ComsumerThread에 의해 바의 크기가 줄어들때까지 대기
			} catch (InterruptedException e) {
				return;
			}
		}
		barSize++;
		repaint(); // 바의 크기가 변했으니 다시 그리기
		notify(); // 기다리는 ConsumerThread 스레드 깨우기
	}

	synchronized public void consume() {
		if (barSize == 0) {
			try {
				wait(); // 바의 크기가 0이면 바의 크기가 0보다 커질 때까지 대기
			} catch (InterruptedException e) {
				return;
			}
		}
		barSize--;
		repaint(); // 바의 크기가 변했으니 다시 그리기
		notify(); // 기다리는 이벤트 스레드 깨우기
	}
}

class TimerFillThread implements Runnable {
	private String mName;

	private Thread mThread;

	private boolean mStop = false;
	private boolean mPause = false;

	private MyLabel bar;

	public TimerFillThread(String name, MyLabel lb) {
		mName = name;
		bar = lb;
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
				bar.fill();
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

	public synchronized void resume() {
		mPause = false;
		notify();
	}
}

public class JC20011705Q12 extends JFrame {
	private MyLabel bar = new MyLabel(100);
	private JButton pauseBtn = new JButton("pause");
	private JButton resumeBtn = new JButton("resume");
	private JButton stopBtn = new JButton("stop");

	private TimerFillThread th = new TimerFillThread("thread", bar);

	public JC20011705Q12() {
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

		setSize(350, 200);
		setVisible(true);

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

		th.start(); // 스레드 시작
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new JC20011705Q12();
	}

}
