package thread_stady2;

import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

import javax.swing.JFrame;
import javax.swing.JTextField;

/**
 * CyclicBarrierは、いくつかのスレッドがバリアにたどりつくまで待ちます。
 * このサンプルではスピードの違う「電車」がまんなかですべての「電車」が
 * そろうまで待ちます。
 *
 */
public class CyclicBarrierTest {

	/** コンストラクタでいくつかのスレッドを待つかを決めます	*/
	private static CyclicBarrier barrier = new CyclicBarrier(7);

	public static void main(String[] args) {
		JFrame jFrame = new JFrame("Barrierサンプル");
		jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		jFrame.setLayout(new GridLayout(0,1));

		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		jFrame.setBounds((screenSize.width-400)/2, (screenSize.height-300)/2, 400, 300);

		//１０個のスレッドを用意する
		for(int i=0; i<10; i++){

			JTextField jTextField = new JTextField();
			jFrame.add(jTextField);

			Runner runner = new Runner(i);

			runner.jTextField = jTextField;

			new Thread(runner).start();
		}
		jFrame.setVisible(true);
	}

	/**
	 *	「電車」という文字を再描画するスレッドクラス
	 *	barrier.await()メソッドによって、次の行動が規定された
	 *	スレッド数が終了するまで待たされています
	 *
	 */
	private static class Runner implements Runnable{

		int number;

		Runner(int number){
			this.number = number;
		}

		JTextField jTextField;

		int speed = (int)(Math.random()*50+50);

		@Override
		public void run() {
			String tr = "電車"+number+">";

			try{
				//50回電車が動く
				for(int i=0; i<50 ;i++){
					jTextField.setText(tr);
					tr = " "+tr;
					Thread.sleep(speed);
				}

				try {
					//みんながそろうまで進めない
					barrier.await();
				} catch (BrokenBarrierException e) {
					e.printStackTrace();
				}
				//50回電車が動く
				for(int j=0; j<50 ;j++){
					jTextField.setText(tr);
					tr = " "+tr;
					Thread.sleep(speed);
				}
			}catch(InterruptedException e){
				e.printStackTrace();
			}
		}
	}
}
