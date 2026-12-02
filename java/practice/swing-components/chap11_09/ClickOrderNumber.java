package chap11_09;

import java.awt.Color;
import java.awt.Container;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.*;

public class ClickOrderNumber extends JFrame {
	private JLabel [] tenLabels = new JLabel[10];
	private int indicator = 0; 
	
	public ClickOrderNumber() {
		super("Ten 레이블 클릭");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(null);
		initNumbers(c);
		replaceNumbers();
		
		setSize(400, 400);
		setVisible(true);
	}
	
	public void initNumbers(Container c) {
		MouseListener listener = new MyMouseListener();
		
		for (int i=0; i<10; i++) {
			tenLabels[i] = new JLabel(String.valueOf(i));
			tenLabels[i].setSize(10, 10);
			tenLabels[i].setForeground(Color.RED);
			c.add(tenLabels[i]);
			
			tenLabels[i].addMouseListener(listener);
		}
	}
	
	class MyMouseListener extends MouseAdapter {
		public void mousePressed(MouseEvent e) {
			JLabel lb = (JLabel)e.getSource();
			if (indicator == Integer.valueOf(lb.getText())) {
				// 순서에 맞게 클릭한 경우
				lb.setVisible(false);
				indicator += 1;
				if (indicator == 10) {
					// 모두 클릭한 경우
					replaceNumbers();
					indicator = 0;
				}
			}
		}
	}
	
	public void replaceNumbers() {
		for (int i=0; i<10; i++) {
			int x = (int)(Math.random() * 350);
			int y = (int)(Math.random() * 350);
			tenLabels[i].setLocation(x, y);
			tenLabels[i].setVisible(true);
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new ClickOrderNumber();
	}

}
