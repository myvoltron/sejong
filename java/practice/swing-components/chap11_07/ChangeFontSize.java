package chap11_07;

import java.awt.*;
import javax.swing.*;
import javax.swing.event.*;

public class ChangeFontSize extends JFrame {
	private JSlider sd = new JSlider(1, 100, 1);
	private JLabel lb = new JLabel("Love Java");

	public ChangeFontSize() {
		super("JSlider Practice Frame");
		setDefaultCloseOperation(EXIT_ON_CLOSE);

		Container c = getContentPane();
		c.setLayout(new BorderLayout());

		c.add(sd, BorderLayout.NORTH);
		c.add(lb, BorderLayout.CENTER);
		
		lb.setFont(new Font("Arial", Font.BOLD, 50));
		
		sd.setPaintLabels(true);
		sd.setMajorTickSpacing(20);
		sd.setMinorTickSpacing(5);
		sd.setPaintTicks(true);
		sd.addChangeListener(new MyChangeListener());

		setSize(400, 200);
		setVisible(true);
	}
	
	class MyChangeListener implements ChangeListener {
		@Override
		public void stateChanged(ChangeEvent e) {
			// TODO Auto-generated method stub
			int size = sd.getValue();
			lb.setFont(new Font("Arial", Font.BOLD, size));
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new ChangeFontSize();
	}

}
