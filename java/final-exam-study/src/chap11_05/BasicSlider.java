package chap11_05;

import java.awt.*;
import javax.swing.*;
import javax.swing.event.*;

public class BasicSlider extends JFrame {
	private JLabel lb = new JLabel("100");
	private JSlider sd = new JSlider(100, 200, 100);
	
	public BasicSlider() {
		super("JSlider Practice Frame");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container container = getContentPane();
		container.setLayout(new FlowLayout());
		
		sd.setPaintLabels(true);
		sd.setMajorTickSpacing(20);
		
		container.add(sd);
		container.add(lb);
		
		sd.addChangeListener(new MyChangeListener());
		
		setSize(300, 200);
		setVisible(true);
	}
	
	class MyChangeListener implements ChangeListener {
		@Override
		public void stateChanged(ChangeEvent e) {
			lb.setText(String.valueOf(sd.getValue()));
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new BasicSlider();
	}

}
