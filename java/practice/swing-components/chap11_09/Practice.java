package chap11_09;

import java.awt.Color;
import java.awt.Container;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class Practice extends JFrame {
	private JLabel [] numbers = new JLabel[10];
	private Container c = getContentPane(); 
	
	private int counter = 0; 
	
 	public Practice() {
 		super("20011705 jiseoplee");
 		setDefaultCloseOperation(EXIT_ON_CLOSE);
 		
 		c.setLayout(null);
 		
 		setNumbers();
 		replaceNumbers();
 		
 		setSize(300, 300);
 		setVisible(true);
	}
 	
 	class MyMouseListener extends MouseAdapter {
 		@Override
 		public void mouseClicked(MouseEvent e) {
 			JLabel lb = (JLabel)e.getSource();
 			int currentValue = Integer.valueOf(lb.getText());
 			if (currentValue == counter) {
 				counter += 1; 
 				
 				if (counter == 10) {
 					// 모두 순서대로 고름!!
 					replaceNumbers();
 					counter = 0;
 				} else {
 					lb.setVisible(false);	
 				}
 			}
 		}
 	}
 	
 	private void setNumbers() {
 		for (int i=0; i<numbers.length; i++) {
 			numbers[i] = new JLabel(String.valueOf(i));
 			numbers[i].setForeground(Color.RED);
 			numbers[i].setSize(10, 10);
 			c.add(numbers[i]);
 			
 			MyMouseListener listener = new MyMouseListener();
 			numbers[i].addMouseListener(listener);
 		}
 	}
 	
 	private void replaceNumbers() {
 		for (int i=0; i<numbers.length; i++) {
 			int x = (int)(Math.random() * 250);
 			int y = (int)(Math.random() * 250);
 			numbers[i].setVisible(true);
 			numbers[i].setLocation(x, y);
 		}
 	}
 	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Practice();
	}

}
