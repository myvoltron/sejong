package chap11_01;

import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;

public class Practice extends JFrame {
	private JCheckBox deactivatedBox = new JCheckBox("버튼 비활성화");
	private JCheckBox hiddenBox = new JCheckBox("버튼 감추기");
	private JButton testBtn = new JButton("test button");
	
	public Practice() {
		super("20011705 jiseoplee"); 
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(new FlowLayout());
		
		c.add(deactivatedBox);
		c.add(hiddenBox);
		c.add(testBtn);
		
		MyItemListener listener = new MyItemListener();
		deactivatedBox.addItemListener(listener);
		hiddenBox.addItemListener(listener);
		
		setSize(300, 200);
		setVisible(true);
	}
	
	class MyItemListener implements ItemListener {
		@Override
		public void itemStateChanged(ItemEvent e) {
			// TODO Auto-generated method stub
			boolean isSelected = e.getStateChange() == ItemEvent.SELECTED;
			if (e.getItem() == deactivatedBox) {
				testBtn.setEnabled(!isSelected);			
			} else {
				testBtn.setVisible(!isSelected);
			}
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Practice();
	}

}
