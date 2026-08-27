package thread_stady10;

import java.util.concurrent.CountDownLatch;



/**
 *
 * フェードイン/アウト等のスレッド処理の間に使用する
 * 純粋なウェイト処置
 * @author ueda
 *
 */
public class WaitTask extends CheckQueu implements Runnable{

	/**	ウェイトタイム	*/
	private int time;

	/**
	 * コンストラクター
	 * @param queuName
	 * @param time
	 * @param countDownLatch
	 */
	WaitTask(String queuName,int time,CountDownLatch countDownLatch){
		super(queuName,countDownLatch);
		this.time = time;
	}


	@Override
	public void run() {
		//ウェイト処理がキューの順番かチェック
		checkFrontQueu();

		try {

			Thread.sleep(time);
			System.out.println(queuName+":");

			//スレッド終了時の処理
			endProcess();

		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		//System.out.println("WaitEnd:"+waitQueuControllTask.getQueControl().linkedBlockingQueue.toString());
	}
}

