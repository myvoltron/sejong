package chap10_05;

import java.awt.Container;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.security.auth.callback.LanguageCallback;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class ClickPractice extends JFrame {
	private JLabel label = new JLabel("C");
	
	public ClickPractice() {
		super("클릭 연습 응용프로그램");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		label.setSize(15, 15);
		
		Container c = getContentPane();
		c.setLayout(null);
		c.add(label);
		
		label.setLocation(100, 100);
		label.addMouseListener(new MyMouseListener());
		
		setSize(300, 200);
		setVisible(true);
	}
	
	class MyMouseListener implements MouseListener {

		@Override
		public void mouseClicked(MouseEvent e) {
			// TODO Auto-generated method stub
			JLabel lb = (JLabel)e.getSource();
			
			int x = (int)(Math.random() * 200);
			int y = (int)(Math.random() * 100);
			
			lb.setLocation(x, y);
		}

		@Override
		public void mousePressed(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void mouseReleased(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void mouseEntered(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void mouseExited(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new ClickPractice();
	}

}
