package kodera;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

public class ReturnAction extends JFrame implements ActionListener{

	public String retVal1 = "no";
	String retVal2 = "submit";

	JRadioButton jRdBtn01 = new JRadioButton("了 承");
	JButton jBtn01 = new JButton("送 信");

	//コールバックインターフェイス
	private Callbacks callbacks;

	public ReturnAction() {};

	//コンストラクター（コールバックインターフェイスのインスタンスをセット）
	public ReturnAction(Callbacks callbacks) {
		super();

		this.callbacks = callbacks;

		//フレームにタイトル
		setTitle("テストフレーム１");

		JPanel jPnl01 = (JPanel)getContentPane();
		jPnl01.add(jRdBtn01);
		jPnl01.add(jBtn01);
		setLayout(new GridLayout(2,1));
		jBtn01.setSize(60, 100);
		jRdBtn01.addActionListener(this);
		jBtn01.addActionListener(this);
		jBtn01.setActionCommand("push");
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		String retVal2 = e.getActionCommand();

		if(retVal2.equals("push")) {
			if(jRdBtn01.isSelected()) {
				retVal1 = "yes";
			}else {
				retVal1 = "no";
			}

			//コールバックメソッド
			callbacks.callbackReturnAction(retVal1);
			setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		}
	}



}
