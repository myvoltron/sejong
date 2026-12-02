package AM03;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class SnowThread implements Runnable {
	private int parentWidth;
	private int parentHeight;

	private Thread mThread;
	private boolean mStop = false;
	private boolean mPause = false;

	private SnowLabel[] snowLabels;

	public SnowThread(SnowLabel[] labels, int w, int h) {
		this.snowLabels = labels;
		parentWidth = w;
		parentHeight = h;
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

				for (SnowLabel snow : snowLabels) {
					snow.fall(parentWidth, parentHeight);
				}

				Thread.sleep(150);
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public synchronized void toggle() {
		mPause = !mPause;
		if (!mPause) {
			notify();
		}
	}

	public void start() {
		if (mThread == null) {
			mThread = new Thread(this);
			mThread.start();
		}
	}
}

class SnowLabel extends JLabel {
	public SnowLabel() {
		super("❉");
		setForeground(Color.WHITE);
		int size = 20;
		setFont(new Font("Arial", Font.BOLD, size));
		setSize(size, size);
	}

	public void fall(int boundaryWidth, int boundaryHeight) {
		Point p = getLocation();

		p.y += 5;

		// 좌우로 흔들리는 효과
		int drift = Math.random() > 0.5 ? 1 : -1;
		p.x += drift;

		if (p.y > boundaryHeight) {
			p.y = -getHeight();
		}

		setLocation(p);
	}
}

class SnowPanel extends JPanel {
	private final int SNOW_COUNT = 50;
	private SnowLabel[] snowLabels = new SnowLabel[SNOW_COUNT];
	private SnowThread snowThread;

	public SnowPanel(int width, int height) {
		setLayout(null);
		setOpaque(false);

		for (int i = 0; i < SNOW_COUNT; i++) {
			snowLabels[i] = new SnowLabel();

			// 초기 위치 랜덤 설정
			int x = (int) (Math.random() * width);
			int y = (int) (Math.random() * height);

			snowLabels[i].setLocation(x, y);
			add(snowLabels[i]);
		}

		snowThread = new SnowThread(snowLabels, width, height);
		snowThread.start();

		addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				snowThread.toggle();
			}
		});
	}
}

public class JCAM20011705E3 extends JFrame {
	private final int FRAME_WIDTH = 500;
	private final int FRAME_HEIGHT = 420;
	private JLabel backgroundLabel;

	public JCAM20011705E3() {
		super("눈 내리는 샤갈의 마을");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(FRAME_WIDTH, FRAME_HEIGHT);

		ImageIcon backImage = loadResizedImage("images/happy_town.jpg", 500, 420);
		backgroundLabel = new JLabel(backImage);

		backgroundLabel.setLayout(new BorderLayout());
		setContentPane(backgroundLabel);

		Container c = getContentPane();
		c.add(new SnowPanel(FRAME_WIDTH, FRAME_HEIGHT));

		setVisible(true);
	}

	private ImageIcon loadResizedImage(String path, int w, int h) {
		ImageIcon original = new ImageIcon(path);
		Image img = original.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
		return new ImageIcon(img);
	}

	public static void main(String[] args) {
		new JCAM20011705E3();
	}
}