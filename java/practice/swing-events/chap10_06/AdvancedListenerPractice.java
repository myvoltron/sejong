package chap10_06;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.lang.classfile.instruction.DiscontinuedInstruction;

import javax.swing.*;

public class AdvancedListenerPractice extends JFrame {
	private JLabel [] numbers = new JLabel[10];
	private CenterPanel c; 
	
	public AdvancedListenerPractice() {
		super("West Grid 프레임");
		setSize(300, 300);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container container = getContentPane();
		container.setLayout(new BorderLayout());
		
		container.add(new WestPanel(), BorderLayout.WEST);
		c = new CenterPanel(); 
		container.add(c, BorderLayout.CENTER);
		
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
				
				MyActionListener listener = new MyActionListener();
				buttons[i].addActionListener(listener);
			}
		}
	}
	
	class MyActionListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			// 버튼 색깔에 맞게 정수의 글자색 변경
			JButton button = (JButton)e.getSource();
			Color currentColor = button.getBackground();
			
			for (int i=0; i<10; i++) {
				numbers[i].setForeground(currentColor); 
			}
		}
	}
	
	class CenterPanel extends JPanel {
		public CenterPanel() {
			setLayout(null);
			
			setNumbers();
			replaceNumbers();
			
			addMouseListener(new MyMouseListener());
		}
		
		private void setNumbers() {
			for (int i=0; i<numbers.length; i++) {
				numbers[i] = new JLabel(String.valueOf(i));
				numbers[i].setForeground(Color.red);
				numbers[i].setSize(10, 10);
				add(numbers[i]);
			}
		}
		
		public void replaceNumbers() {
			for (int i=0; i<numbers.length; i++) {
				int x = (int)(Math.random()*150) + 50;
				int y = (int)(Math.random()*150) + 50;
				numbers[i].setLocation(x, y);
			}
		}
	}
	
	class MyMouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			c.replaceNumbers();
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new AdvancedListenerPractice();
	}
}
