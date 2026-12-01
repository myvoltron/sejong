package Quiz10;

import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

public class JC20011705Q10 extends JFrame {
	private JTextField tf = new JTextField(10);
	private Vector<Integer> v = new Vector<Integer>(); 
	private JList<Integer> nameList = new JList<Integer>(v);
	private JButton jb1 = new JButton("Average");
	private JLabel lb1 = new JLabel("Not Computed");
	
	public JC20011705Q10() {
		super("20011705 jiseoplee"); 
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		v.add(90);
		v.add(95);
		
		nameList.setVisibleRowCount(5);
		nameList.setFixedCellWidth(100);
		
		Container c = getContentPane();
		c.setLayout(new FlowLayout());
		
		c.add(new JLabel("이름 입력 후 <Enter> 키"));
		c.add(tf);
		c.add(new JScrollPane(nameList));
		c.add(jb1);
		c.add(lb1);
		
		setSize(350, 300);
		setVisible(true);
		
		tf.addActionListener(new ActionListener() {	
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				JTextField t = (JTextField)e.getSource();
				int value = Integer.valueOf(t.getText());
				v.add(value);
				t.setText("");
				nameList.setListData(v);
			}
		});
		
		jb1.addActionListener(new ActionListener() {	
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				double avg = 0;
				for (int n: v) {
					avg += n;
				}
				avg /= v.size();
				
				lb1.setText(String.valueOf(avg));
			}
		});
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new JC20011705Q10();
	}

}
