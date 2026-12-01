package chap09_02;

import java.awt.*;
import javax.swing.*;

public class BasicBorderLayout extends JFrame {
	private JButton northButton = new JButton("North");
	private JButton westButton = new JButton("West");
	private JButton centerhButton = new JButton("Center");
	private JButton eastButton = new JButton("East");
	private JButton southButton = new JButton("South");
	
	public BasicBorderLayout() {
		super("BorderLayout 배치 관리자 연습");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(400, 150);
		
		Container c = getContentPane();
		c.setLayout(new BorderLayout(5, 7));
		c.setBackground(Color.YELLOW);
		
		c.add(northButton, BorderLayout.NORTH);
		c.add(westButton, BorderLayout.WEST);
		c.add(centerhButton, BorderLayout.CENTER);
		c.add(eastButton, BorderLayout.EAST);
		c.add(southButton, BorderLayout.SOUTH);
		
		setVisible(true);
	}
	
	public static void main(String args[]) {
		new BasicBorderLayout();
	}
}
