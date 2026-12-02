package chap09_05;

import java.awt.*;
import javax.swing.*;

public class ColorMatrixGridLayout extends JFrame {
	private final Color [] colors = { 
		    Color.RED, 
		    Color.ORANGE, 
		    Color.YELLOW, 
		    Color.GREEN, 
		    Color.MAGENTA, 
		    Color.BLUE, 
		    Color.CYAN, 
		    Color.DARK_GRAY, 
		    Color.WHITE, 
		    Color.BLACK,
		    Color.PINK,         // 분홍색
		    Color.LIGHT_GRAY,   // 밝은 회색
		    Color.GRAY,         // 회색
		    Color.ORANGE.brighter(), // 기존 주황색보다 더 밝은 주황색
		    Color.YELLOW.darker(),   // 기존 노란색보다 어두운 노란색 (황토색 느낌)
		    Color.BLUE.brighter()    // 기존 파란색보다 더 밝은 파란색
		};
	
	public ColorMatrixGridLayout() {
		super("4x4 Color 프레임");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(600, 150);
		
		Container container = getContentPane();
		container.setLayout(new GridLayout(4, 4));
		
		for (int i=0; i<16; i++) {
			JLabel label = new JLabel(String.valueOf(i));
			label.setBackground(colors[i]);
			label.setOpaque(true);
			container.add(label);
		}
		
		setVisible(true);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new ColorMatrixGridLayout();
	}

}
