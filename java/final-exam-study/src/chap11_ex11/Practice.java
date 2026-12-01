package chap11_ex11;

import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

public class Practice extends JFrame {
	private JTextField tf = new JTextField(10);
	private Vector<String> vectorS = new Vector<String>(); 
	private JList<String> list = new JList<String>(vectorS);
	
	public Practice() {
		// TODO Auto-generated constructor stub
		super("20011705 jiseoplee");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane(); 
		c.setLayout(new FlowLayout());
		
		c.add(new JLabel("이름 입력 후 <Enter> 키"));
		c.add(tf);
		c.add(new JScrollPane(list));
		
		list.setVisibleRowCount(5);
		list.setFixedCellWidth(100);
		
		tf.addActionListener(new ActionListener() {	
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				JTextField tField = (JTextField)e.getSource();
				vectorS.add(tField.getText());
				list.setListData(vectorS);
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
