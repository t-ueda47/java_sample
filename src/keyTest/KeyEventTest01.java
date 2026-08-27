/**
 *
 * 		コンポーネント内部でキーイベントを監視する
 *
 */

package keyTest;

import java.awt.AWTEvent;
import java.awt.event.KeyEvent;

import javax.swing.JFrame;

public class KeyEventTest01 extends JFrame{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	public static void main(String[] args) {
		KeyEventTest01 w=new KeyEventTest01("KeyEventTest");
		w.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		w.setSize(350,250);					//解像度
		w.setVisible(true);
	}

	KeyEventTest01(String title){
		super(title);
		enableEvents(AWTEvent.KEY_EVENT_MASK);
	}

	protected void processKeyEvent(KeyEvent e){
		int id=e.getID();
		System.out.println("キーが押されました");
		if(id==KeyEvent.KEY_PRESSED){
			System.out.println("キーが押されました");
		}
		if(id==KeyEvent.KEY_TYPED){
			System.out.println("キーがタイプされました");
		}
		if(id==KeyEvent.KEY_RELEASED){
			System.out.println("キーが離されました");
		}
	}

}
