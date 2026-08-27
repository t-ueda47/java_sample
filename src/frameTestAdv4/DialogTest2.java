/**
 * ダイアログを出力する実験。
 * 選択肢あり。オリジナルアイコンを最後に貼っている。
 *
 */


package frameTestAdv4;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JToolBar;

public class DialogTest2 extends JFrame{

	JPanel pane;

	public static void main(String[] args) {
		DialogTest2 w= new DialogTest2("DialogTest2");
		w.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		w.setSize(550,300);											//解像度
		w.setVisible(true);

	}
//--------------------------------------------------------------
	public DialogTest2(String title) {
		super(title);
		pane=(JPanel)getContentPane();

		//画面上（北）に横並びのツールバーを作成
		JToolBar tool=new JToolBar();
		pane.add(tool,BorderLayout.NORTH);

		tool.add(new Dialog02A("Option Dialog"));

	}
//--------------------------------------------------------------
/**『ダイアログの中身を作成するクラスＡ』
 * AbstractAction とは、ボタンなど操作された際に何らかのアクションを
 * 起こすべきコンポーネントのアクションを記述するための骨格である。
 * このクラスはアクションの骨格が実装されている抽象クラスで、
 * actionPerformed(java.awt.event.ActionEvent) という抽象メソッドを持つ。
 * このメソッドをオーバーライドすることにより、ボタンが押された際の動作を
 * 記述することができる (ボタンが押された際にこのメソッドが呼び出される)。
 */
	class Dialog02A extends AbstractAction{

	private static final long serialVersionUID = 1L;

		public Dialog02A(String text){
			super(text);
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			//Object[] msg={"大阪がいちばん","東北がいちばん","やっぱり外国がいい","家に居るのがいちばん"};
			Object[] msg={"もし休日があったら"+"\n"+"どこの街に行ってみたいですか？"};
			Object[] option={"大阪がいちばん","東北がいちばん","やっぱり外国がいい","家に居るのがいちばん"};

			//戻り値は選択枝の順番に対応して、０からである。なにも選択しない場合には－１。
			int ans=JOptionPane.showOptionDialog(pane, msg, "OptionDIalog",JOptionPane.DEFAULT_OPTION,
					JOptionPane.PLAIN_MESSAGE,
					new ImageIcon("src/frameTestAdv4/pen1_20.gif"),option,option[0]);


		}
	}


}
