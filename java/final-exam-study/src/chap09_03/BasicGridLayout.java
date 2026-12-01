package chap09_03;

import java.awt.Container;
import java.awt.GridLayout;

import javax.swing.*;

public class BasicGridLayout extends JFrame {
	public BasicGridLayout() {
		super("GridLayout으로 10개의 버튼을 배치한 프레임");
		setSize(450, 200);
		
		Container c = getContentPane();
		c.setLayout(new GridLayout(1, 10));
		
		for (int i=0; i<10; i++) {
			JButton button = new JButton(String.valueOf(i));
			c.add(button);
		}
		
		setVisible(true);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new BasicGridLayout();
	}

}
