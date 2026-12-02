package chap11_06;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class BasicTextArea extends JFrame {
	private JTextArea ta = new JTextArea(7, 20);
	private JSlider sd = new JSlider(0, 100, 0);
	
	public BasicTextArea() {
		super("TextArea Practice Frame");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setBackground(Color.LIGHT_GRAY);
		c.setLayout(new FlowLayout(FlowLayout.CENTER));
		
		ta.setFocusable(true);
		
		sd.setMinorTickSpacing(5);
		sd.setPaintLabels(true);
		sd.setPaintTicks(true);
		sd.setPaintTrack(true);
		sd.setMajorTickSpacing(20);
		
		c.add(ta);
		c.add(sd);
		
		ta.addKeyListener(new MyKeyListener());
		sd.addChangeListener(new MyChangeListener());
		
		setSize(250, 200);
		setVisible(true);
	}
	
	class MyKeyListener extends KeyAdapter {
		public void keyTyped(KeyEvent e) {
			sd.setValue(ta.getText().length());
		}
	}
	
	class MyChangeListener implements ChangeListener {
		@Override
		public void stateChanged(ChangeEvent e) {
			int currentSliderValue = sd.getValue();
			if (currentSliderValue < ta.getText().length()) {
				// 슬라이더 크기만큼 글자 자르기
			 	ta.setText(ta.getText().substring(0, currentSliderValue));
				ta.requestFocus();
			}
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new BasicTextArea();
	}

}
