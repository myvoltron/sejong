package chap11_04;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class AdvancedCalculator extends JFrame {
	private JTextField inpuTextField = new JTextField(10);
	private JButton button = new JButton("계산");
	private String [] strings = { "5만원", "1만원", "1천원", "500원", "100원", "50원", "10원", "1원"};
	private int [] units = { 50000, 10000, 1000, 500, 100, 50, 10 , 1};
	private JTextField [] outpuTextFields = new JTextField[8];
	private JCheckBox [] unitCheckBoxes = new JCheckBox[7];
	
	public AdvancedCalculator() {
		super("Money Changer with CheckBox");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container container = getContentPane();
		container.setLayout(new BorderLayout());
		container.setBackground(Color.YELLOW);
		
		container.add(new NorthPanel(), BorderLayout.NORTH);
		container.add(new JLabel("        "), BorderLayout.WEST);
		container.add(new CenterPanel(), BorderLayout.CENTER);
		container.add(new JLabel("        "), BorderLayout.EAST);
		
		button.addActionListener(new ActionListener() {	
			@Override
			public void actionPerformed(ActionEvent e) {
				int price = Integer.valueOf(inpuTextField.getText());
				for (int i=0; i<units.length; i++) {
					if (i < 7) {
						if (!unitCheckBoxes[i].isSelected()) {
							outpuTextFields[i].setText(String.valueOf(0));
							continue;	
						}
					} 
					int current = price / units[i];
					outpuTextFields[i].setText(String.valueOf(current));
					price = price % units[i];
				}
			}
		});
		
		setSize(300, 400);
		setVisible(true);
	}
	
	class NorthPanel extends JPanel {
		public NorthPanel() {
			setOpaque(false);
			setLayout(new FlowLayout());
			add(new JLabel("금액"));
			add(inpuTextField);
			add(button);
		}
	}
	
	class CenterPanel extends JPanel {
		public CenterPanel() {
			setOpaque(false);
			setLayout(new GridLayout(8, 2));
			
			for (int i=0; i<8; i++) {
				add(new JLabel(strings[i]));
				outpuTextFields[i] = new JTextField(7);
				add(outpuTextFields[i]);
				if (i < 7) {
					unitCheckBoxes[i] = new JCheckBox();
					add(unitCheckBoxes[i]);	
				} 
			}
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new AdvancedCalculator();
	}

}
