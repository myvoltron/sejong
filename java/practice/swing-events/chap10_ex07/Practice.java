package chap10_ex07;

import java.awt.Color;
import java.awt.Container;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class Practice extends JFrame {
	private JLabel lb = new JLabel(); 
	
	public Practice() {
		// TODO Auto-generated constructor stub
		super("20011705 jiseoplee");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.add(lb);
		
		c.addKeyListener(new KeyListener() {			
			@Override
			public void keyTyped(KeyEvent e) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void keyReleased(KeyEvent e) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void keyPressed(KeyEvent e) {
				// TODO Auto-generated method stub
				Container c = (Container)e.getSource();
				
				lb.setText(e.getKeyText(e.getKeyCode()));
				if (e.getKeyCode() == KeyEvent.VK_F1) {
					c.setBackground(Color.GREEN);
				} else if (e.getKeyChar() == '%') {
					c.setBackground(Color.YELLOW);
				}
			}
		});
		
		setSize(300, 300);
		setVisible(true);
		
		c.setFocusable(true);
		c.requestFocus();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Practice();
	}

}
