package chap10_07;

import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;

public class ClickCounter extends JFrame {
	private JButton [] buttons = new JButton[5];
	
	public ClickCounter() {
		super("클릭 횟수 카운트");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(new FlowLayout());
		
		MyActionListener listener = new MyActionListener();
		for (int i=0; i<5; i++) {
			buttons[i] = new JButton("0");
			c.add(buttons[i]);
			
			buttons[i].addActionListener(listener);
		}
		
		setSize(450, 150);
		setVisible(true);
	}
	
	class MyActionListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			JButton button = (JButton)e.getSource();
			int count = Integer.valueOf(button.getText());
			button.setText(String.valueOf(count + 1));
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new ClickCounter();
	}
}
