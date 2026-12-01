package chap09_06;

import java.awt.Color;
import java.awt.Container;

import javax.swing.*;

public class RandomJLabel extends JFrame {
	public RandomJLabel() {
		super("배치관리자 없는 컨테이너");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(300, 300);
		
		Container container = getContentPane();
		container.setLayout(null);
		for (int i=0; i<20; i++) {
			JLabel label = new JLabel();
			label.setSize(10, 10);
			
			int x = (int)(Math.random()*240 + 10);
			int y = (int)(Math.random()*240 + 10);
			label.setLocation(x, y);
			
			int r = (int)(Math.random()*256);
			int g = (int)(Math.random()*256);
			int b = (int)(Math.random()*256);
			label.setOpaque(true);
			label.setBackground(new Color(r, g, b));
			
			container.add(label);
		}
		
		setVisible(true);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new RandomJLabel();
	}
}
