package chap13_06;

import javax.swing.JFrame;

public class ShakingFrame extends JFrame implements Runnable {
	public ShakingFrame() {
		super("진동하는 프레임 만들기");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Thread th = new Thread(this);
		
		setSize(400, 400);
		setVisible(true);
		setLocation(100, 100);
		
		th.start();
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new ShakingFrame();
	}

	@Override
	public void run() {
		while (true) {
			try {
				Thread.sleep(200);
				
				int x = (int)(Math.random()*90) + 20;
				int y = (int)(Math.random()*90) + 20;
				setLocation(x, y);
			} catch (InterruptedException e) {
				// TODO: handle exception
				return; 
			}
		}
	}
}
