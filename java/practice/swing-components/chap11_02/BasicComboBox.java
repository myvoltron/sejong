package chap11_02;

import java.awt.event.*;
import java.awt.*;
import javax.swing.*;

public class BasicComboBox extends JFrame {
	private JTextField textField = new JTextField(10);
	private JComboBox<String> combo = new JComboBox<String>();
	
	public BasicComboBox() {
		super("JTextField with JComboBox");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container container = getContentPane();
		container.setLayout(new FlowLayout());
		
		container.add(textField);
		container.add(combo);
		
		textField.addActionListener(new ActionListener() {	
			@Override
			public void actionPerformed(ActionEvent e) {
				JTextField textField = (JTextField)e.getSource();
				combo.addItem(textField.getText());
				textField.setText("");
			}
		});
		
		setSize(300, 300);
		setVisible(true);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new BasicComboBox();
	}

}
