package chap11_05;

import java.awt.Container;
import java.awt.FlowLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class Practice extends JFrame {
	private JSlider sd = new JSlider(100, 200, 100);
	private JLabel lb = new JLabel("100");
	
	public Practice() {
		super("20011705 jiseoplee");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(new FlowLayout());
		
		sd.setMajorTickSpacing(20);
		sd.setPaintLabels(true);
		
		c.add(sd);
		c.add(lb);
		
		sd.addChangeListener(new ChangeListener() {	
			@Override
			public void stateChanged(ChangeEvent e) {
				// TODO Auto-generated method stub
				JSlider slider = (JSlider)e.getSource();
				lb.setText(String.valueOf(slider.getValue()));
			}
		});
		
		setSize(300, 200);
		setVisible(true);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Practice();
	}

}
