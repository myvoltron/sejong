package chap11_07;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class Practice extends JFrame {
	private JSlider sd = new JSlider(1, 100, 1);
	private JLabel lb = new JLabel("Love Java"); 
	
	public Practice() {
		super("20011705 jiseoplee");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(new BorderLayout());
		
		sd.setPaintLabels(true);
		sd.setPaintTicks(true);
		sd.setMajorTickSpacing(20);
		sd.setMinorTickSpacing(5);
		sd.setValue(lb.getFont().getSize());
		
		lb.setHorizontalAlignment(JLabel.CENTER);
		
		c.add(sd, BorderLayout.NORTH);
		c.add(lb, BorderLayout.CENTER);
		
		sd.addChangeListener(new ChangeListener() {	
			@Override
			public void stateChanged(ChangeEvent e) {
				// TODO Auto-generated method stub
				JSlider s = (JSlider)e.getSource();
				int fontSize = s.getValue();
				lb.setFont(new Font("Arial", Font.PLAIN, fontSize));
			}
		});
		
		setSize(400, 300);
		setVisible(true);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Practice();
	}

}
