package Quiz07;

import java.awt.BorderLayout;
import java.awt.Container;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class JC20011705Q07 extends JFrame {
	public JC20011705Q07() {
		super("20011705 jiseoplee"); 
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane(); 
		c.setLayout(new BorderLayout());
		
		c.add(new JButton("add"), BorderLayout.NORTH);
		c.add(new JButton("div"), BorderLayout.WEST);
		c.add(new JButton("mul"), BorderLayout.EAST);
		
		JPanel centerPanel = new JPanel(); 
		centerPanel.add(new JButton("Calculate"));
		centerPanel.add(new JButton("jiseoplee"));
		
		c.add(centerPanel, BorderLayout.CENTER);
		c.add(new JButton("sub"), BorderLayout.SOUTH);
		
		setSize(300, 250);
		setVisible(true);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new JC20011705Q07();
	}
}
