package chap10_02;

import java.awt.Color;
import java.awt.Container;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.*;

public class BackgroundColorMouseDrag extends JFrame {
	private Container c;
	public BackgroundColorMouseDrag() {
		super("누르는 동안 노란색으로");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		c = getContentPane();
		c.addMouseListener(new MyMouseListener());
		c.setBackground(Color.green);
		
		setSize(200, 100);
		setVisible(true);
	}
	
	class MyMouseListener implements MouseListener {

		@Override
		public void mouseClicked(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void mousePressed(MouseEvent e) {
			// TODO Auto-generated method stub
			c.setBackground(Color.YELLOW);
		}

		@Override
		public void mouseReleased(MouseEvent e) {
			// TODO Auto-generated method stub
			c.setBackground(Color.GREEN);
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
		new BackgroundColorMouseDrag();
	}

}
