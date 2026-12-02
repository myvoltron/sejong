package chap11_02;

import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JTextField;

public class Practice extends JFrame {
//	private Vector<String> vs = new Vector<String>();
	private JComboBox<String> comb = new JComboBox<String>(); 
	private JTextField tf = new JTextField(10);
	
	public Practice() {
		super("20011705 jiseoplee"); 
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane(); 
		c.setLayout(new FlowLayout());
		c.add(tf);
		c.add(comb);
		
		tf.addActionListener(new MyActionListener());
		comb.setSize(getPreferredSize());
		
		setSize(300, 200);
		setVisible(true);
	}
	
	class MyActionListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			JTextField textField = (JTextField)e.getSource();
			comb.addItem(textField.getText());
			textField.setText("");
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Practice();
	}

}
