package chap11_06;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.JSlider;
import javax.swing.JTextArea;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class Practice extends JFrame {
	private JTextArea ta = new JTextArea(7, 10);
	private JSlider sd = new JSlider(0, 100, 0);
	
	public Practice() {
		super("20011705 jiseoplee");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		sd.setPaintLabels(true);
		sd.setPaintTicks(true);
		sd.setMajorTickSpacing(20);
		sd.setMinorTickSpacing(5);
		
		Container c = getContentPane();
		c.setLayout(new BorderLayout());
		c.add(ta, BorderLayout.NORTH);
		c.add(sd, BorderLayout.SOUTH);
		
		ta.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				// TODO Auto-generated method stub
				int size = ta.getText().length();
				sd.setValue(size);
			}
		});
		
		sd.addChangeListener(new ChangeListener() {	
			@Override
			public void stateChanged(ChangeEvent e) {
				// TODO Auto-generated method stub
				JSlider s = (JSlider)e.getSource();
				int v = s.getValue();
				String currentString = ta.getText();
				ta.setText(currentString.substring(0, v));
			}
		});
		
		setSize(400, 200);
		setVisible(true);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Practice();
	}
}
