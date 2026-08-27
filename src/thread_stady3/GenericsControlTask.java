package thread_stady3;

import java.util.concurrent.CountDownLatch;

/**
 * 各スレッドをコントロールするインスタンスを持つジェネリッククラスを作成。
 * 各スレッドを生成時にそのジェネリッククラスを通して特性化する。
 * メイン処理では、その特性化したスレッドを使用。
 *
 */

public class GenericsControlTask {
	/**
	 *
	 * 複数のスレッドをコントロールする
	 * ジェネリックなクラスを定義
	 * @author ueda
	 * @param <T>
	 */
	private static class Example<T>{

		//待ち合わせをするスレッド数を指定
		CountDownLatch mLatch = new CountDownLatch(1);

		private T param;

		public CountDownLatch getmLatch() {
			return mLatch;
		}

		public void setmLatch(CountDownLatch mLatch) {
			this.mLatch = mLatch;
		}

		//getterメソッド
		public T getParam() {
			return param;
		}

		//setterメソッド
		public void setParam(T param) {
			this.param = param;
		}
	}

	/**
	 * タスク１
	 */
	static class Task extends Thread{

		int num;
		String str;
		CountDownLatch mLatch;

		Task(int num,String str,CountDownLatch mLatch){
			this.num=num;
			this.str=str;
			this.mLatch=mLatch;
		}

		@Override
		public void run() {

			//スレッド開始時にスレッド名を表示
			System.out.println("Main:Start");
				try {
					for(;num>0;num--){

						Thread.sleep(500);
						System.out.println(str+":"+num);
					}

				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				//カウントダウン
		        mLatch.countDown();
			//スレッド開始時にスレッド名を表示
			System.out.println("Main:End");
		}
	}

	/**
	 * タスク２
	 */
	static class SubTask extends Thread{
		int num;
		String str;
		CountDownLatch mLatch;

		SubTask(int num,String str,CountDownLatch mLatch){
			this.num=num;
			this.str=str;
			this.mLatch=mLatch;
		}

		@Override
		public void run() {

			//スレッド開始時にスレッド名を表示
			System.out.println("SubTask:Start");
				try {
					/**スレッドが終了するまで（countDownメソッドが叩かれるまで）
		        	 * このスレッドは待機状態になります。
		        	 */
					mLatch.await();
					for(;num<10;num++){
						Thread.sleep(500);
						System.out.println(str+":"+num);
					}

				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			//スレッド開始時にスレッド名を表示
			System.out.println("SubTask:End");
		}
	}


	/**
	 * メイン処理
	 * @param args
	 */
	public static void main(String[] args) {

		Example<Task> exampleTask = new Example<Task>();
		exampleTask.setParam(new Task(10,"main",exampleTask.getmLatch()));
		exampleTask.param.start();

		Example<SubTask> exampleSubTask = new Example<SubTask>();
		exampleSubTask.setParam(new SubTask(0,"sub",exampleTask.getmLatch()));
		exampleSubTask.param.start();


	}

}
