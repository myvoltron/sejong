package chap10_04;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MovementBlock extends JFrame {
	private JLabel [] lbs = new JLabel[25];
	private int x = 2;
	private int y = 2; 
	
	public MovementBlock() {
		super("상하좌우 키로 블록 움직이기");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(new BorderLayout());
		c.add(new NorthPanel(), BorderLayout.NORTH);
		c.add(new CenterPanel(), BorderLayout.CENTER);
		
		c.setFocusable(true);
		c.requestFocus();
		
		c.addKeyListener(new MyKeyListener());
		
		setSize(300, 300);
		setVisible(true);
	}
	
	class NorthPanel extends JPanel {
		public NorthPanel() {
			add(new JLabel("상하좌우 키로 블록을 이동시킬 수 있습니다."));
		}
	}
	
	class CenterPanel extends JPanel {
		public CenterPanel() {
			setLayout(new GridLayout(5, 5, 1, 1));
			setBackground(Color.PINK);
			
			for (int i=0; i<lbs.length; i++) {
				lbs[i] = new JLabel();
				lbs[i].setBackground(Color.white);
				if (i == 12) {
					lbs[i].setBackground(Color.blue);	
				}
				lbs[i].setOpaque(true);
				add(lbs[i]);
			}
		}
	}
	
	class MyKeyListener implements KeyListener {

		@Override
		public void keyTyped(KeyEvent e) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void keyPressed(KeyEvent e) {
			// TODO Auto-generated method stub
			int index = x * 5 + y; 
			lbs[index].setBackground(Color.WHITE);
			
			switch (e.getKeyCode()) {
			case KeyEvent.VK_LEFT: 
				y -= 1;
				if (y <= 0) {
					y = 0;
				}
				break;
			case KeyEvent.VK_UP:
				x -= 1;
				if (x <= 0) {
					x = 0;
				}
				break;
			case KeyEvent.VK_RIGHT:
				y += 1;
				if (y >= 4) {
					y = 4;
				}
				break;
			case KeyEvent.VK_DOWN:
				x += 1;
				if (x >= 4) {
					x = 4;
				}
				break;
			default:
				break;
			}
			
			index = x * 5 + y;
			lbs[index].setBackground(Color.blue);
		}

		@Override
		public void keyReleased(KeyEvent e) {
			// TODO Auto-generated method stub
			
		}
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new MovementBlock();
	}

}
