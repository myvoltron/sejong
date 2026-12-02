package chap09_04;

import java.awt.*;
import javax.swing.*;

public class ColorGridLayout extends JFrame {
	private final Color [] colors = { Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.MAGENTA, Color.BLUE, Color.CYAN, Color.DARK_GRAY, Color.WHITE, Color.BLACK };
	
	public ColorGridLayout() {
		super("배경색을 가진 10개의 버튼");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(600, 200);
		
		Container c = getContentPane();
		c.setLayout(new GridLayout(1, 10));
		
		for (int i=0; i<10; i++) {
			JButton button = new JButton(String.valueOf(i));
			button.setOpaque(true);
			button.setBorderPainted(false);
			button.setBackground(colors[i]);
			c.add(button);
		}
		
		setVisible(true);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new ColorGridLayout();
	}
}
