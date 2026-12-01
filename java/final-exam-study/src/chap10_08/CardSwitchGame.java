package chap10_08;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Iterator;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class CardSwitchGame extends JFrame {
	private JLabel [] selectedLabels = new JLabel[2];
	
 	public CardSwitchGame() {
		super("카드 스위치 게임");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane(); 
		c.setLayout(new GridLayout(3, 4, 10, 10));
		
		MyMouseListener listener = new MyMouseListener();
		for (int i=0; i<12; i++) {
			JLabel lb = new JLabel(String.valueOf(i + 1));
			lb.setBackground(Color.YELLOW);
			lb.setOpaque(true);
			lb.setHorizontalAlignment(JLabel.CENTER);
			lb.setFont(lb.getFont().deriveFont(30));
			
			c.add(lb);
			
			lb.addMouseListener(listener);
		}
		
		setSize(400, 200);
		setVisible(true);
	}
 	
 	class MyMouseListener extends MouseAdapter {
 		@Override
 		public void mouseClicked(MouseEvent e) {
 			JLabel lb = (JLabel)e.getSource();
 			
 			if (selectedLabels[0] == null) {
 				selectedLabels[0] = lb;
 				selectedLabels[0].setBackground(Color.GRAY);
 			} else if (selectedLabels[0] != null && selectedLabels[1] == null) {
 				selectedLabels[1] = lb;
 				selectedLabels[1].setBackground(Color.GRAY);
 				switchNumber(selectedLabels[0], selectedLabels[1]);
 			} else {
 				selectedLabels[0].setBackground(Color.YELLOW);
 				selectedLabels[1].setBackground(Color.YELLOW);
 				selectedLabels[0] = null;
 				selectedLabels[1] = null;
 				
 				selectedLabels[0] = lb;
 				selectedLabels[0].setBackground(Color.GRAY);
 			}
 		}
 		
 		private void switchNumber(JLabel lb1, JLabel lb2) {
 			String tmp = lb2.getText();
 			lb2.setText(lb1.getText());
 			lb1.setText(tmp);
 		}
 	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new CardSwitchGame();
	}

}
