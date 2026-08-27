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
public class FadeInChara1 extends FadeInCharaSuper{

	Chara1QueuControllTask chara1QueuControllTask = Chara1QueuControllTask.getInstance();
	WaitQueuControllTask waitQueuControllTask = WaitQueuControllTask.getInstance();

	FadeInChara1(String msg,CountDownLatch mLatch){
		super(msg,mLatch);
		chara1QueuControllTask .fadeInQueuSet(msg);
	}

	@Override
	public void run() {

		System.out.println(msg+"スタート");

		//Queuの先頭に該当要素が見つかるまでループ
		while (!chara1QueuControllTask.getQueControl().linkedBlockingQueue.peek().equals(msg)) {}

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
			chara1QueuControllTask.getQueControl().linkedBlockingQueue.take();
			//カウントダウン
	        mLatch.countDown();

		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}
}

