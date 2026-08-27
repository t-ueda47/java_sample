package thread_stady7;

import java.util.concurrent.CountDownLatch;

/**
 * コールバック「AskMove」を実装。
 * このクラスのスレッドがスタートすると同時に
 * AskMoveのスレッドを動かし、同スレッド終了時に起動sうる
 * コールバックメソッド「callbackMethod」内で開始フラグをonにしています。
 *
 * @author ueda
 *
 */
public class FadeOutChara1 extends WaitCheck{

	String Msg;
	Chara1QueuControllTask chara1QueuControllTask = Chara1QueuControllTask.getInstance();
	WaitQueuControllTask waitQueuControllTask = WaitQueuControllTask.getInstance();
	CountDownLatch mLatch;

	FadeOutChara1(String Msg,CountDownLatch mLatch){
		this.Msg = Msg;
		chara1QueuControllTask.fadeOutQueuSet(Msg);
		this.mLatch = mLatch;
	}

	@Override
	public void run() {

		System.out.println(Msg+"スタート");

		//Queuの先頭に該当要素が見つかるまでループ
		while (!chara1QueuControllTask.getQueControl().linkedBlockingQueue.peek().equals(Msg)) {}

		System.out.println(Msg+"チェック１クリア");

		while(checkWaitStart()){}

		System.out.println(Msg+"チェック２クリア");

		try {
			for(int num=0; num<4; num++){

				Thread.sleep(100);
				System.out.println(Msg+":"+num);

			}

		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		try {
			chara1QueuControllTask.getQueControl().linkedBlockingQueue.take();
			//カウントダウン
	        mLatch.countDown();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}

}

