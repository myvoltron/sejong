package chap09_01;

import java.awt.*;
import javax.swing.*;

public class BasicSwing extends JFrame {
	public BasicSwing() {
		super("Make a Window using Swing");
		
		this.setSize(400, 150);
		
		Container c = this.getContentPane();
		c.setBackground(Color.YELLOW);
		
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		this.setVisible(true);
	}

	public static void main(String[] args) {
		new BasicSwing();
	}

}
