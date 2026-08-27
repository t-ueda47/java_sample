package thread_stady10;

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
public class FadeOutChara1 extends CheckQueu implements Runnable{

	FadeOutChara1(String queuName,boolean noWait,CountDownLatch countDownLatch){
		super(queuName,noWait,countDownLatch);
	}

	@Override
	public void run() {

		checkFrontQueu();

		try {
			for(int num=0; num<4; num++){

				Thread.sleep(100);
				System.out.println(queuName+":"+num);

			}

			//スレッド終了時の処理
			endProcess();

		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}

