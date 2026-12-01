package chap10_03;

import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class ShiftJLabel extends JFrame {
	private JLabel lb = new JLabel("Love Java"); 
	
	public ShiftJLabel() {
		super("Left 키로 shift 하기");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(new FlowLayout());
		
		lb.setFont(new Font("Arial", Font.BOLD, 20));
		c.add(lb); 
		
		lb.setFocusable(true);
		lb.requestFocus();
		lb.addKeyListener(new MyKeyListener());
		
		setSize(300, 200);
		setVisible(true);
	}
	
	class MyKeyListener implements KeyListener {

		@Override
		public void keyTyped(KeyEvent e) {
			// TODO Auto-generated method stub
		}

		@Override
		public void keyPressed(KeyEvent e) {
			// TODO Auto-generated method stub
			if (e.getKeyCode() == KeyEvent.VK_LEFT) {
				JLabel lb = (JLabel)e.getSource();
				String str = lb.getText();
				lb.setText(str.substring(1) + str.substring(0, 1));
			}			
		}

		@Override
		public void keyReleased(KeyEvent e) {
			// TODO Auto-generated method stub
			
		}
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new ShiftJLabel();
	}

}
