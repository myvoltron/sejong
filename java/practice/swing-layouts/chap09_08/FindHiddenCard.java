package chap09_08;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.GridLayout;

import javax.swing.*;

public class FindHiddenCard extends JFrame {
	public FindHiddenCard() {
		super("16장의 카드의 뒷면에 숨겨진 이미지 찾기");
		setSize(300, 400);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container container = getContentPane();
		container.setLayout(new BorderLayout());
		
		container.add(new NorthPanel(), BorderLayout.NORTH);
		container.add(new JLabel("      "), BorderLayout.WEST);
		container.add(new CenterPanel(), BorderLayout.CENTER);
		container.add(new JLabel("      "), BorderLayout.EAST);
		container.add(new SouthPanel(), BorderLayout.SOUTH);
		
		setVisible(true);
	}
	
	class NorthPanel extends JPanel {
		public NorthPanel() {
			setBackground(Color.YELLOW);
			setOpaque(true);
			
			add(new JLabel("숨겨진 이미지 찾기"));
		}
	}
	
	class CenterPanel extends JPanel {
		private JLabel [] cards = new JLabel[16];
		
		public CenterPanel() {
			setLayout(new GridLayout(4, 4, 5, 5));
			setBackground(Color.WHITE);
			
			for (int i=0; i<16; i++) {
				cards[i] = new JLabel(String.valueOf(i));
				cards[i].setBackground(Color.GREEN);
				cards[i].setOpaque(true);
				add(cards[i]);
			}
		}
	}
	
	class SouthPanel extends JPanel {
		private JButton startButton = new JButton("실행 시작");
		
		public SouthPanel() {
			setBackground(Color.YELLOW);
			setOpaque(true);
			
			add(startButton);
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new FindHiddenCard();
	}

}
