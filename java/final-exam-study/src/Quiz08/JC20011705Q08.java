package Quiz08;

import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;

public class JC20011705Q08 extends JFrame {
	private JButton btn1 = new JButton("Action");
	private JButton btn2 = new JButton("Ready");
	
	public JC20011705Q08() {
		super("20011705 jiseoplee");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane(); 
		c.setLayout(new FlowLayout());
		
		c.add(btn1);
		c.add(btn2); 
		
		MyActionListener listener = new MyActionListener();
		btn1.addActionListener(listener);
		btn2.addActionListener(listener);
		
		setSize(350, 150);
		setVisible(true);
	}
	
	class MyActionListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			JButton btn = (JButton)e.getSource();
			String str = btn.getText(); 
			
			if (str.equals("Action")) {
				str = "Shoot!";
			} else if (str.equals("Ready")) {
				str = "go";
			} else if (str.equals("Shoot!")) {
				str = "Action";
			} else if (str.equals("go")) {
				str = "Ready";
			}
			
			btn.setText(str);
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new JC20011705Q08();
	}

}
