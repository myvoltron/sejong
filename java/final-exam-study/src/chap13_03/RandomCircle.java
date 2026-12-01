package chap13_03;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class CirclePanel extends JPanel implements Runnable {
	private int x = 100; // 원이 그려지는 위치
	private int y = 100;

	private Thread mThread;

	private boolean mStop = false;
	private boolean mPause = false;

	public CirclePanel() {
		this.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				if (mThread == null && !mPause) {
					start();
				} else if (!mPause) {
					pause();
				} else {
					resume();
				}
			}
		});

	}

	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.setColor(Color.MAGENTA);
		g.drawOval(x, y, 50, 50); // (x, y)에서 50x50 크기 원
	}

	@Override
	public void run() {
		try {
			while (!mStop) {
				synchronized (this) {
					while (mPause) {
						wait();
					}
				}

				Thread.sleep(500);
				// 원이 그려지는 위치를 랜덤하게 갱신
				x = (int) (Math.random() * this.getWidth()); // 패널의 범위 내에서 선택
				y = (int) (Math.random() * this.getHeight());
				repaint();

			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	public void start() {
		if (mThread == null) {
			mThread = new Thread(this, "random circle");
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

public class RandomCircle extends JFrame {
	public RandomCircle() {
		super("원을 0.5초마다 움직이게 하기");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setContentPane(new CirclePanel());
		setSize(250, 250);
		setVisible(true);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new RandomCircle();
	}

}
