package chap11_04;

import java.awt.Color;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Practice extends JFrame {
	private JTextField tf = new JTextField(10);
	private JButton calcBtn = new JButton("계산");
	
	private JTextField [] results = new JTextField[8];
	private JCheckBox [] includeBoxs = new JCheckBox[7];
	private String [] units = {"50000", "10000", "1000", "500", "100", "50", "10", "1"};
	
	public Practice() {
		super("20011705 jiseoplee");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setBackground(Color.YELLOW);
		
		c.setLayout(new FlowLayout());
		c.add(new NorthPanel());
		c.add(new CenterPanel());
		
		calcBtn.addActionListener(new ActionListener() {	
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				int money = Integer.valueOf(tf.getText());
				for (int i=0; i<8; i++) {
					if (i < 7) {
						if (!includeBoxs[i].isSelected()) {
							results[i].setText("0");
							continue;
						} 
					}
					int unit = Integer.valueOf(units[i]);
					results[i].setText(String.valueOf(money / unit));
					money %= unit;
				}
			}
		});
		
		tf.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				JTextField textField = (JTextField)e.getSource();
				int money = Integer.valueOf(textField.getText());
				for (int i=0; i<8; i++) {
					if (i < 7) {
						if (!includeBoxs[i].isSelected()) {
							results[i].setText("0");
							continue;
						} 
					}
					int unit = Integer.valueOf(units[i]);
					results[i].setText(String.valueOf(money / unit));
					money %= unit;
				}
			}
		});
		
		setSize(300, 350);
		setVisible(true);
	}
	
	class NorthPanel extends JPanel {
		public NorthPanel() {
			setOpaque(false);
			
			add(new JLabel("금액"));
			add(tf);
			add(calcBtn); 
		}
	}
	
	class CenterPanel extends JPanel {
		public CenterPanel() {
			setOpaque(false);
			
			setLayout(new GridLayout(8, 3));
			for (int i=0; i<8; i++) {
				add(new JLabel(units[i]));
				results[i] = new JTextField(7);
				results[i].setEditable(false);
				add(results[i]);
				if (i < 7) {
					includeBoxs[i] = new JCheckBox();
					add(includeBoxs[i]);
				}
			}
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Practice();
	}

}
