package chap11_ex09;

import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class Practice extends JFrame {
	private JTextField tf = new JTextField(20);
	private JTextArea ta = new JTextArea(10, 20);

	public Practice() {
		// TODO Auto-generated constructor stub
		super("20011705 jiseoplee"); 
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane(); 
		c.setLayout(new FlowLayout(FlowLayout.CENTER));
		
		c.add(new JLabel("입력 후 <Enter> 키를 입력하세요"));
		c.add(tf);
		c.add(new JScrollPane(ta));
		
		ta.setEditable(false);
		
		tf.addActionListener(new ActionListener() {	
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				JTextField tField = (JTextField)e.getSource();
				String text = tField.getText();
				
				ta.append(text + "\n");
//				ta.setText(ta.getText() + text + "\n");
				
				tField.setText("");
			}
		});
		
		setSize(300, 300);
		setVisible(true);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Practice();
	}
}
