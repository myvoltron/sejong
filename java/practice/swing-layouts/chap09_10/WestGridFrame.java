package chap09_10;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.GridLayout;
import java.lang.classfile.instruction.DiscontinuedInstruction;

import javax.swing.*;

public class WestGridFrame extends JFrame {
	public WestGridFrame() {
		super("West Grid 프레임");
		setSize(300, 300);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container container = getContentPane();
		container.setLayout(new BorderLayout());
		
		container.add(new WestPanel(), BorderLayout.WEST);
		container.add(new CenterPanel(), BorderLayout.CENTER);
		
		setVisible(true);
	}
	
	class WestPanel extends JPanel {
		private JButton [] buttons = new JButton[10];
		
		public WestPanel() {
			setLayout(new GridLayout(10, 1));
			
			for (int i=0; i<buttons.length; i++) {
				buttons[i] = new JButton();
				
				int r = (int)(Math.random()*256);
				int g = (int)(Math.random()*256);
				int b = (int)(Math.random()*256);
				
				buttons[i].setBackground(new Color(r, g, b));
				buttons[i].setOpaque(true);
				buttons[i].setBorderPainted(false);
				
				add(buttons[i]);
			}
		}
	}
	
	class CenterPanel extends JPanel {
		private JLabel [] numbers = new JLabel[10];
		
		public CenterPanel() {
			setLayout(null);
			
			setNumbers();
		}
		
		public void setNumbers() {
			for (int i=0; i<numbers.length; i++) {
				numbers[i] = new JLabel(String.valueOf(i));
				numbers[i].setForeground(Color.red);
				numbers[i].setSize(10, 10);
				
				int x = (int)(Math.random()*150) + 50;
				int y = (int)(Math.random()*150) + 50;
				numbers[i].setLocation(x, y);
				
				add(numbers[i]);
			}
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new WestGridFrame();
	}
}
