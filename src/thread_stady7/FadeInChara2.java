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
public class FadeInChara2 extends FadeInCharaSuper{

	Chara2QueuControllTask chara2QueuControllTask = Chara2QueuControllTask.getInstance();
	WaitQueuControllTask waitQueuControllTask = WaitQueuControllTask.getInstance();

	FadeInChara2(String msg,CountDownLatch mLatch){
		super(msg,mLatch);
		chara2QueuControllTask.fadeInQueuSet(msg);
	}

	@Override
	public void run() {

		System.out.println(msg+"スタート");

		//Queuの先頭に該当要素が見つかるまでループ
		while (!chara2QueuControllTask.getQueControl().linkedBlockingQueue.peek().equals(msg)) {}

		System.out.println(msg+"チェック１クリア");

		while(checkWaitStart()){}

		System.out.println(msg+"チェック２クリア");

		try {
			for(int num=0; num<4; num++){

				Thread.sleep(100);
				System.out.println(msg+":"+num);

			}

		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		try {
			chara2QueuControllTask.getQueControl().linkedBlockingQueue.take();
			//カウントダウン
	        mLatch.countDown();

		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}
}

