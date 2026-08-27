package thread_stady7;

import java.util.concurrent.CountDownLatch;

/**
 *
 * @author ueda
 *
 */
public class WaitTask implements Runnable{

	int time;
	WaitQueuControllTask waitQueuControllTask = WaitQueuControllTask.getInstance();
	CountDownLatch mLatch;

	WaitTask(int time,CountDownLatch mLatch){
		this.time = time;
		this.mLatch = mLatch;
	}

	@Override
	public void run() {

		System.out.println("Wait:スタート");

		waitQueuControllTask.getQueControl().linkedBlockingQueue.offer("WaitStart");
		System.out.println("waitSet:"+waitQueuControllTask.getQueControl().linkedBlockingQueue.toString());

    	/**４つのスレッドが終了するまで（countDownメソッドが叩かれるまで）
    	 * このスレッドは待機状態になります。
    	 */
		try {
			mLatch.await();
		} catch (InterruptedException e1) {
			e1.printStackTrace();
		}

		try {
			for(int num=0; num<4; num++){

				Thread.sleep(time);
				System.out.println("WaitStart"+":"+num);

			}

		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		try {
			waitQueuControllTask.getQueControl().linkedBlockingQueue.take();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("WaitEnd:"+waitQueuControllTask.getQueControl().linkedBlockingQueue.toString());

	}
}

