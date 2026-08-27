package thread_stady3;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class QueAndGenericsControlTask {

	/**
	 * Queをコントロールするクラス
	 * BlockingQueue<T>をインスタンスに持つ
	 * スレッドはBlockingQueue<T>を直接使わずに
	 * このクラスのインスタンスを通じて、takeとputを行う。
	 *
	 *
	 */
	static class QueControl<T>{
		BlockingQueue<T> blockingQueue;
		int threadAmount;

		/**
		 * BlockingQueのインスタンスを生成
		 * @param threadAmount
		 */
		void makeBlickingQueInstance(int threadAmount){
			blockingQueue = new LinkedBlockingQueue<T>(threadAmount);
		}

		public BlockingQueue<T> getBlockingQueue() {
			return blockingQueue;
		}

		public void setBlockingQueue(BlockingQueue<T> blockingQueue) {
			this.blockingQueue = blockingQueue;
		}

		public int getThreadNum() {
			return threadAmount;
		}

		public void setThreadNum(int threadAmount) {
			this.threadAmount = threadAmount;
		}
	}

	static class MainTask extends Thread{

		QueControl<String> queControl;

		MainTask(QueControl<String> queControl){
			this.queControl = queControl;
		}

		@Override
		public void run() {
			try {
				queControl.blockingQueue.take();
			} catch (InterruptedException e1) {
				e1.printStackTrace();
			}
			//スレッド開始時にスレッド名を表示
			System.out.println("Main:Start");
				try {
					for(int num=0; num<10; num++){

						Thread.sleep(500);
						System.out.println("Main:"+num);
					}

					queControl.blockingQueue.put("OK");

				} catch (InterruptedException e) {
					e.printStackTrace();
				}

			//スレッド終了時にスレッド名を表示
			System.out.println("Main:End");
		}
	}

	static class SubTask extends Thread{

		QueControl<String> queControl;

		SubTask(QueControl<String> queControl){
			this.queControl = queControl;
		}

		@Override
		public void run() {
			try {
				queControl.blockingQueue.take();
			} catch (InterruptedException e1) {
				e1.printStackTrace();
			}
			//スレッド開始時にスレッド名を表示
			System.out.println("Sub:Start");
				try {
					for(int num=0; num<10; num++){

						Thread.sleep(500);
						System.out.println("Sub:"+num);
					}

				} catch (InterruptedException e) {
					e.printStackTrace();
				}

			//スレッド終了時にスレッド名を表示
			System.out.println("Sub:End");
		}
	}


	/**
	 * メイン処理
	 * @param args
	 */
	public static void main(String[] args) {

		QueControl<String> queControl = new QueControl<String>();

		queControl.makeBlickingQueInstance(1);

		try {
			queControl.blockingQueue.put("OK");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		MainTask mainTask = new MainTask(queControl);
		mainTask.start();

		SubTask subTask = new SubTask(queControl);
		subTask.start();

	}

}
