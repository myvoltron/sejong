package chap10_01;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class BasicMouseListener extends JFrame {
	private JLabel lb = new JLabel("사랑해 자바");
	
	public BasicMouseListener() {
		super("마우스 올리고 내리기");
		
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container container = getContentPane();
		container.setLayout(new FlowLayout());
		
		lb.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				JLabel l = (JLabel)e.getSource();
				l.setText("Love Java");
			}
			
			@Override
			public void mouseExited(MouseEvent e) {
				JLabel l = (JLabel)e.getSource();
				l.setText("사랑해 자바");
			}
		});
		container.add(lb);
		
		setSize(300, 300);
		setVisible(true);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new BasicMouseListener();
	}
}
