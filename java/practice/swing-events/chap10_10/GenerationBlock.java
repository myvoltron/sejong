package chap10_10;

import java.awt.Color;
import java.awt.Container;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class GenerationBlock extends JFrame {
	public GenerationBlock() {
		super("블록 생성 및 드래그 배치");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(null);
		
		c.addKeyListener(new MyKeyListener());
		
		c.setFocusable(true);
		c.requestFocus();
		
		setSize(400, 400);
		setVisible(true);
	}
	
	class MyKeyListener implements KeyListener {

		@Override
		public void keyTyped(KeyEvent e) {
			// TODO Auto-generated method stub
			Container c = (Container)e.getSource();
			if (e.getKeyChar() == 'm') {
				JLabel lb = new JLabel();
				lb.setSize(80, 80);
				
				int r = (int)(Math.random()*256);
				int g = (int)(Math.random()*256);
				int b = (int)(Math.random()*256);
				
				lb.setBackground(new Color(r, g, b));
				lb.setOpaque(true);
				
				c.add(lb);
				lb.setLocation(100, 100);
				
				MyMouseDragListener listener = new MyMouseDragListener();
				lb.addMouseListener(listener);
				lb.addMouseMotionListener(listener);
			}
		}

		@Override
		public void keyPressed(KeyEvent e) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void keyReleased(KeyEvent e) {
			// TODO Auto-generated method stub
			
		}	
	}
	
	class MyMouseDragListener extends MouseAdapter {
		public void mouseDragged(MouseEvent e){
			JLabel lb = (JLabel)e.getSource();
			lb.setLocation(e.getPoint());
			
			Container c = getContentPane();
			c.requestFocus();
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new GenerationBlock();
	}
}
