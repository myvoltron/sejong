package chap10_09;

import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class MouseWheelFontSize extends JFrame {
	public MouseWheelFontSize() {
		super("마우스 휠을 굴려 폰트 사이즈 조절하기");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(new FlowLayout());
		
		JLabel lb = new JLabel("Love Java");
		c.add(lb);
		
		MyMouseWheelListener listener = new MyMouseWheelListener();
		lb.addMouseWheelListener(listener);
		
		setSize(300, 150);
		setVisible(true);
	}
	
	class MyMouseWheelListener implements MouseWheelListener {
		@Override
		public void mouseWheelMoved(MouseWheelEvent e) {
			// TODO Auto-generated method stub
			JLabel lb = (JLabel)e.getSource();
			int fontSize = lb.getFont().getSize();
			
			if (e.getWheelRotation() > 0) {
				// down -> 글자 커지기
				fontSize += 5;
			} else {
				// up -> 글자 작아지기
				fontSize -= 5; 
				if (fontSize <= 5) 
					fontSize = 5;
			}
			lb.setFont(lb.getFont().deriveFont(fontSize));
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new MouseWheelFontSize();
	}

}
