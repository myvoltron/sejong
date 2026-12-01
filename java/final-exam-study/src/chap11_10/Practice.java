package chap11_10;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Practice extends JFrame {
	private String [] sentences = {
            "I am visiting my grandparents this weekend",
            "We bought many new clothes yesterday",
            "She always studies hard for good grades",
            "Do you remember the last restaurant name?",
            "We must discuss the new proposal details",
            "Tomorrow's weather will be sunny and warm",
            "He forgot his wallet and bought nothing",
            "Ask me if you have any questions",
            "Chores took almost an hour this morning",
            "Where is the nearest subway station?"
    };
	private int currentSentenceIndex = 0;
	private Vector<String> correctOrder;
	
	private JButton newTextBtn = new JButton("New Text");
	
	private JLabel progressLabel = new JLabel("");
	private Vector<JLabel> progressVector = new Vector<JLabel>();
	
	private CenterPanel centerPanel = new CenterPanel(); 
	
	private void initEnv() {
		currentSentenceIndex = 0;
		correctOrder = null;
		
		progressLabel.setText("");
		progressVector.removeAllElements();	
	}
	
	public Practice() {
		super("20011705 jiseoplee");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(new BorderLayout());
		
		newTextBtn.addActionListener(new MyActionListener());
		
		c.add(new NorthPanel(), BorderLayout.NORTH);
		c.add(centerPanel, BorderLayout.CENTER);
		c.add(new SouthPanel(), BorderLayout.SOUTH);
		
		setSize(400, 380);
		setVisible(true);
	}
	
	class MyActionListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			initEnv();
			
			currentSentenceIndex = (int)(Math.random() * sentences.length);
			String [] strs = sentences[currentSentenceIndex].split(" ");
			correctOrder = new Vector<String>();
			for (String str: strs) {
				correctOrder.add(str);
			}
			
			// 단어 배치 함수 호출
			centerPanel.restoreWords();
			centerPanel.setWords(correctOrder);
			centerPanel.replaceWords();
		}
	}
	
	class NorthPanel extends JPanel {
		public NorthPanel() {
			setBackground(Color.LIGHT_GRAY);
			
			setLayout(new FlowLayout());
			
			add(new JLabel("단어 조합 게임! 순서대로 단어를 클릭하세요~~"));
			add(newTextBtn);
		}
	}
	
	class CenterPanel extends JPanel {
		private JLabel [] words; 
		
		public CenterPanel() {
			setBackground(Color.WHITE);
			setLayout(null);
		}
		
		public void restoreWords() {
			if (words != null) {
				for (int i=0; i<words.length; i++) {
					words[i].setVisible(false);
					remove(words[i]);
				}	
				words = null;
			}
		}
		
		public void setWords(Vector<String> v) {
			MyMouseListener listener = new MyMouseListener();
			
			words = new JLabel[v.size()];
			for (int i=0; i<v.size(); i++) {
				words[i] = new JLabel(v.get(i));
				words[i].setSize(100, 20);
				add(words[i]);
				
				words[i].addMouseListener(listener);
			}
		}
		
		public void replaceWords() {
			for (int i=0; i<words.length; i++) {
				int x = (int)(Math.random() * 250);
				int y = (int)(Math.random() * 250);
				words[i].setLocation(x, y);
			}
		}
	}
	
	class MyMouseListener extends MouseAdapter {
		@Override
	    public void mouseClicked(MouseEvent e) {
			JLabel lb = (JLabel)e.getSource();
			if (progressVector.contains(lb)) {
				return;
			}
			
			lb.setForeground(Color.LIGHT_GRAY);
			lb.setEnabled(false);
			
			String current = progressLabel.getText();
			progressLabel.setText(current.concat(lb.getText() + " "));
			progressVector.add(lb);
			
			if (progressVector.size() == correctOrder.size()) {
				boolean isCorrect = true;
				for (int i=0; i<correctOrder.size(); i++) {
					if (!progressVector.get(i).getText().equals(correctOrder.get(i))) {
						isCorrect = false;
						break;
					}
				}
				
				String result = progressLabel.getText();
				if (!isCorrect) {
					progressLabel.setText(result.concat(">> 실패!"));	
				} else {
					progressLabel.setText(result.concat(">> 성공!"));
				}
			}
		}
	}
	
	class SouthPanel extends JPanel {
		public SouthPanel() {
			setBackground(Color.YELLOW);
			
			setLayout(new FlowLayout());
			
			add(new JLabel(">> "));
			add(progressLabel);
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Practice();
	}

}
