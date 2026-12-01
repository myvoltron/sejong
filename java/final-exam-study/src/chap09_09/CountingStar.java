package chap09_09;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;

import javax.swing.*;

public class CountingStar extends JFrame {
	private JLabel [] starLabels = new JLabel[15];
	
	public CountingStar() {
		super("랜덤한 별을 가진 프레임");
		setSize(300, 350);
		
		Container container = getContentPane();
		container.setLayout(new BorderLayout());
		
		container.add(new NorthPanel(), BorderLayout.NORTH);
		container.add(new CenterPanel(), BorderLayout.CENTER);
		container.add(new SouthPanel(), BorderLayout.SOUTH);
		
		setVisible(true);
	}
	
	class NorthPanel extends JPanel {
		private JTextField countTextField = new JTextField(10);
		private JButton generationButton = new JButton("별 만들기");
		
		public NorthPanel() {
			setBackground(Color.GRAY);
			setOpaque(true);
			
			add(new JLabel("별 개수"));
			add(countTextField);
			add(generationButton);
		}
	}
	
	class CenterPanel extends JPanel {
		private JButton refreshButton = new JButton("Refresh");
		
		public CenterPanel() {
			setBackground(Color.WHITE);
			setLayout(null);
			
			refreshButton.setSize(70, 20);
			refreshButton.setLocation(10, 10);
			add(refreshButton);
			
			setStars();
		}
		
		public void setStars() {
			for (int i=0; i<15; i++) {
				starLabels[i] = new JLabel("*");
				
				starLabels[i].setSize(10, 10);
				starLabels[i].setForeground(Color.RED);
				
				int x = (int)(Math.random()*280);
				int y = (int)(Math.random()*180);
				starLabels[i].setLocation(x, y);
				
				add(starLabels[i]);
			}
		}
	}
	
	class SouthPanel extends JPanel {
		private JButton exitButton = new JButton("Exit");
		
		public SouthPanel() {
			setBackground(Color.YELLOW);
			setOpaque(true);
			add(exitButton);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new CountingStar();
	}

}
