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
public class Message extends WaitCheck{

	String Msg;
	MessageQueuControllTask messageQueControllTask = MessageQueuControllTask.getInstance();
	WaitQueuControllTask waitQueuControllTask = WaitQueuControllTask.getInstance();
	CountDownLatch mLatch;

	Message(String Msg,CountDownLatch mLatch){
		this.Msg = Msg;
		messageQueControllTask.msgQueuSet(Msg);
		this.mLatch = mLatch;
	}

	@Override
	public void run() {

		System.out.println(Msg+"スタート");

		while (!messageQueControllTask.getQueControl().linkedBlockingQueue.peek().equals(Msg)) {}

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
			messageQueControllTask.getQueControl().linkedBlockingQueue.take();
			//カウントダウン
	        mLatch.countDown();

		} catch (InterruptedException e) {
		}

	}
}

