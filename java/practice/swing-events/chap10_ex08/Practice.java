package chap10_ex08;
import java.awt.Container;
import java.awt.Point;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class Practice extends JFrame {
	public Practice() {
		// TODO Auto-generated constructor stub
		super("20011705 jiseoplee");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		JLabel lb = new JLabel("HELLO");
		lb.setSize(100, 100);
		lb.setLocation(50, 50);
		
		Container c = getContentPane();
		c.setLayout(null);
		
		c.add(lb);
		
		lb.addKeyListener(new KeyListener() {
			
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
				JLabel label = (JLabel)e.getSource();
				Point current = label.getLocation(); 
				
				switch (e.getKeyCode()) {
				case KeyEvent.VK_LEFT:
					current.x -= 10;
					break;
				case KeyEvent.VK_RIGHT:
					current.x += 10;
					break;
				case KeyEvent.VK_UP:
					current.y -= 10;
					break;
				case KeyEvent.VK_DOWN:
					current.y += 10;
					break;
				default:
					
				}
				
				label.setLocation(current);
				
				label.requestFocus();
			}
		});
		
		lb.setFocusable(true);
		lb.requestFocus();
		
		setSize(300, 300);
		setVisible(true);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Practice();
	}

}
