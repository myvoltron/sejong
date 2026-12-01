package chap09_07;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.GridLayout;

import javax.swing.*;

public class SwingCalculator extends JFrame {
	private JTextField inpuTextField = new JTextField(15);
	private JTextField outpuTextField = new JTextField(15);
	
	public SwingCalculator() {
		super("자바 스윙 계산기");
		setSize(300, 400);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container container = getContentPane();
		container.setLayout(new BorderLayout());
		
		container.add(new NorthPanel(), BorderLayout.NORTH);
		container.add(new CenterPanel(), BorderLayout.CENTER);
		container.add(new SouthPanel(), BorderLayout.SOUTH);
		
		setVisible(true);
	}
	
	class NorthPanel extends JPanel {
		public NorthPanel() {
			setOpaque(true);
			setBackground(Color.GRAY);
			add(new JLabel("수식"));
			add(inpuTextField);
		}
	}
	
	class CenterPanel extends JPanel {
		private JButton cButton = new JButton("C");
		private JButton unButton = new JButton("UN");
		private JButton bkButton = new JButton("BK");
		private JButton divButton = new JButton("/");
		private JButton mulButton = new JButton("x");
		private JButton subButton = new JButton("-");
		private JButton plusButton = new JButton("+");
		private JButton modButton = new JButton("%");
		private JButton dotButton = new JButton(".");
		private JButton resultButton = new JButton("=");
		
		private JButton zeroButton = new JButton("0");
		private JButton oneButton = new JButton("1");
		private JButton twoButton = new JButton("2");
		private JButton threeButton = new JButton("3");
		private JButton foreButton = new JButton("4");
		private JButton fiveButton = new JButton("5");
		private JButton sixButton = new JButton("6");
		private JButton sevenButton = new JButton("7");
		private JButton eightButton = new JButton("8");
		private JButton nineButton = new JButton("9");
		
		public CenterPanel() {
			setLayout(new GridLayout(5, 4));
			
			resultButton.setBackground(Color.MAGENTA);
			resultButton.setOpaque(true);
			resultButton.setBorderPainted(false);
			
			add(cButton);
			add(unButton);
			add(bkButton);
			add(divButton);
			add(sevenButton);
			add(eightButton);
			add(nineButton);
			add(mulButton);
			add(foreButton);
			add(fiveButton);
			add(sixButton);
			add(subButton);
			add(oneButton);
			add(twoButton);
			add(threeButton);
			add(plusButton);
			add(zeroButton);
			add(dotButton);
			add(resultButton);
			add(modButton);
		}
	}
	
	class SouthPanel extends JPanel {
		public SouthPanel() {
			setOpaque(true);
			setBackground(Color.YELLOW);
			add(new JLabel("계산 결과"));
			add(outpuTextField);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new SwingCalculator();
	}

}
