package thread_stady2;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import javax.swing.*;

/**
 * 【Conditionの実験】
 * wait/notifyでスレッド間の同期を行ったのですが、
 * wait/notifyは対象オブジェクトでsynchronizedする必要がありました。
 * ということは、逆にいうとsynchronizedブロックひとつにつきひとつの
 * 同期オブジェクトしか使えないということです。
 * そこで、Lock/Conditionを使うともっと柔軟に同期オブジェクトを使うことができます。
 * とりあえず、wait/notifyサンプルと同じことをLock/Conditionでやってみました。
 *
 */

public class Lock_Condition {

	public static void main(String[] args) {
		JFrame jFrame = new JFrame("Lockサンプル");
		jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		jFrame.setLayout(new FlowLayout());

		final JTextField jTextField = new JTextField();
		jTextField.setColumns(12);
		jFrame.add(jTextField);

		//ロック用オブジェクト
		final Lock lock =new ReentrantLock();

		//Conditionのインスタンスを取得
		final Condition condition = lock.newCondition();

		final boolean[] flag = {false};

		//スレッド
		final Thread thread = new Thread(){
			@Override
			public void run() {
				try {
					/**
					 * lockの取得
					 * waitメソッドでsynchronizedが必要だったように、
					 * awaitメソッドではその元になったロックオブジェクトを
					 * lockしておく必要があります。
					 *
					 */
					lock.lock();

					for(int i = 10; i > 0; --i){
						jTextField.setText("カウント" + i);
						Thread.sleep(1000);
					}

					jTextField.setText("待機中");
					flag[0] = false;

					//falseの間待機
					while(!flag[0]){
						//スレッドを待機させる
						condition.await();
					}

                    jTextField.setText("きた！");
                } catch (InterruptedException ex) {
                	jTextField.setText("中断");
                }finally{
                    lock.unlock();
                }
            }

        };
		thread.start();

		//再開ボタン作成
		JButton replayBtn = new JButton("再開");;
		jFrame.add(replayBtn);

		replayBtn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//ボタン押されたらnotify
				try{
					/**
					 * lockを使った排他処理
					 * notifyメソッドの代わりはsignalメソッドです。
					 * awaitの場合と同様にlockが必要です。
					 * ここで、waitの再開条件がみたせるようにしておきます。
					 *
					 */
					lock.lock();

					//再開flagをon
					flag[0] = true;
					//スレッド再開
					condition.signal();
				}finally{
					lock.unlock();
				}
			}
		});

		//中断ボタン作成
		JButton stopBtn = new JButton("中断");
		jFrame.add(stopBtn);

		stopBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                thread.interrupt();
            }
        });
		/**
		 * これはフレームの中に追加されている
		 * コンポーネント（部品）の数により、
		 * フレームのサイズを最適化してくれるメソッド。
		 */
		jFrame.pack();
		jFrame.setVisible(true);
	}

}
