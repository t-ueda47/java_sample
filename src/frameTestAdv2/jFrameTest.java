package frameTestAdv2;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class jFrameTest extends JFrame implements ActionListener{
	private static final long serialVersionUID = 1L;
	private JPanel jContentPane = null;
	private JButton jButton = null;

	/**
	 * This is the default constructor
	 */
	public jFrameTest() {
		super();
		initialize();
	}

	/**
	 * This method initializes this
	 *
	 * @return void
	 */
	private void initialize() {
		this.setSize(300, 200);
		this.setContentPane(getJContentPane());
		this.setTitle("JFrame");
	}

	/**
	* This method initializes jContentPane
	*
	* @return javax.swing.JPanel
	*/
	private JPanel getJContentPane() {
		if (jContentPane == null) {
			GridBagConstraints gridBagConstraints = new GridBagConstraints();
			gridBagConstraints.gridx = 0;
			gridBagConstraints.gridy = 0;
			jContentPane = new JPanel();
			jContentPane.setLayout(new GridBagLayout());
			jContentPane.add(getJButton(), gridBagConstraints);
		}
		return jContentPane;
	}

	/**
	 * This method initializes jButton
	 *
	 * @return javax.swing.JButton
	 */
	private JButton getJButton() {
		if (jButton == null) {
			jButton = new JButton();
			jButton.setText("jButton");
			jButton.addActionListener(this);
		}
		return jButton;
	}

	//ボタン入力リスナー
	public void actionPerformed(ActionEvent event) {
		String cmd = event.getActionCommand();
		if("jButton".equals(cmd)){
			jFrameTest jtest = new jFrameTest();
			jtest.setVisible(true);
			System.out.println("new");
		}
	}

	public static void main(String[] args) {
		jFrameTest test = null;
		test = new jFrameTest();
		test.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		test.setVisible(true);

	}
}
