/**
 * ダイアログを出力する実験。
 * 選択肢はなし。オリジナルアイコンを最後に貼っている。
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

public class DialogTest extends JFrame{

	JPanel pane;

	public static void main(String[] args) {
		DialogTest w= new DialogTest("DialogTest");
		w.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		w.setSize(550,300);											//解像度
		w.setVisible(true);

	}
//--------------------------------------------------------------
	public DialogTest(String title) {
		super(title);
		pane=(JPanel)getContentPane();

		//画面上（北）に横並びのツールバーを作成
		JToolBar tool=new JToolBar();
		pane.add(tool,BorderLayout.NORTH);

		tool.add(new Dialog02A("Error Icon"));
		tool.add(new Dialog02B("Information Icon"));
		tool.add(new Dialog02C("Warning Icon"));
		tool.add(new Dialog02D("Question Icon"));
		tool.add(new Dialog02E("Plain Icon"));
		tool.add(new Dialog02F("Original Icon"));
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
			Object[] msg={"1st line","2nd line","3rd line","4th line"};
			/**
			 * 第一引数：ダイアログを表示するFrameを指定する。nullの場合、または
			 * parentComponentにFrameがない場合は、デフォルトのFrameが使用。
			 * 第二引数：表示するObject。単に文字列を表示するならString型の値を指定
			 * すればいいですし、JLabelクラスなどのオブジェクトを指定しても構いません。
			 * 第三引数：ダイアログのタイトルをString型で指定。
			 * 第四引数：ダイアログのメッセージタイプを表すint型の値を指定します。
			 * 			JOptionPane.ERROR_MESSAGE	エラーメッセージ
			 * 			JOptionPane.INFORMATION_MESSAGE	情報メッセージ
			 * 			JOptionPane.WARNING_MESSAGE		警告メッセージ
			 * 			JOptionPane.QUESTION_MESSAGE	質問メッセージ
			 * 			JOptionPane.PLAIN_MESSAGE		アイコン非表示
			 */
			JOptionPane.showMessageDialog(pane, msg, "Error",JOptionPane.ERROR_MESSAGE);
		}
	}
//--------------------------------------------------------------
class Dialog02B extends AbstractAction{

	private static final long serialVersionUID = 1L;

		public Dialog02B(String text){
			super(text);
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			Object[] msg={"1st line","2nd line","3rd line","4th line"};

			JOptionPane.showMessageDialog(pane, msg, "Information",JOptionPane.INFORMATION_MESSAGE);
		}
	}
//--------------------------------------------------------------
class Dialog02C extends AbstractAction{

	private static final long serialVersionUID = 1L;

		public Dialog02C(String text){
			super(text);
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			Object[] msg={"1st line","2nd line","3rd line","4th line"};

			JOptionPane.showMessageDialog(pane, msg, "Warning",JOptionPane.WARNING_MESSAGE);
		}
	}
//--------------------------------------------------------------
class Dialog02D extends AbstractAction{

	private static final long serialVersionUID = 1L;

		public Dialog02D(String text){
			super(text);
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			Object[] msg={"1st line","2nd line","3rd line","4th line"};

			JOptionPane.showMessageDialog(pane, msg, "Question",JOptionPane.QUESTION_MESSAGE);
		}
	}
//--------------------------------------------------------------
class Dialog02E extends AbstractAction{

	private static final long serialVersionUID = 1L;

		public Dialog02E(String text){
			super(text);
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			Object[] msg={"1st line","2nd line","3rd line","4th line"};

			JOptionPane.showMessageDialog(pane, msg, "Plain",JOptionPane.PLAIN_MESSAGE);
		}
	}
//--------------------------------------------------------------
//オリジナルアイコンを貼る
class Dialog02F extends AbstractAction{

	private static final long serialVersionUID = 1L;

		public Dialog02F(String text){
			super(text);
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			Object[] msg={"モスクワ","ワシントン","リオデジャネイロ","シドニー"};

			JOptionPane.showMessageDialog(pane, msg, "Original",JOptionPane.PLAIN_MESSAGE,
					new ImageIcon("src/frameTestAdv4/pen1_20.gif"));
		}
	}


}
