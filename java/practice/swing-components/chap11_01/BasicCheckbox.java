package chap11_01;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class BasicCheckbox extends JFrame {
	private JCheckBox deactivateButton = new JCheckBox("버튼 비활성화");
	private JCheckBox hiddenButton = new JCheckBox("버튼 감추기");
	private JButton testButton = new JButton("test button");
	
	public BasicCheckbox() {
		super("CheckBox");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container container = getContentPane();
		container.setLayout(new FlowLayout());
		
		container.add(deactivateButton);
		container.add(hiddenButton);
		container.add(testButton);
		
		MyItemListener listener = new MyItemListener();
		deactivateButton.addItemListener(listener);
		hiddenButton.addItemListener(listener);
		
		setSize(250, 120);
		setVisible(true);
	}
	
	class MyItemListener implements ItemListener {
		@Override
		public void itemStateChanged(ItemEvent e) {
			// TODO Auto-generated method stub
			if (e.getStateChange() == ItemEvent.SELECTED) {
				if (e.getItem() == deactivateButton) {
					testButton.setEnabled(false);
				} else {
					testButton.setVisible(false);
				}
			} else if (e.getStateChange() == ItemEvent.DESELECTED) {
				if (e.getItem() == deactivateButton) {
					testButton.setEnabled(true);
				} else {
					testButton.setVisible(true);
				}
			}
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new BasicCheckbox();
	}
}
