package thread_stady2;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 【タスクを単一のスレッドで実行】
 *
 * ExecutorServiceでは、Threadオブジェクトをそのまま生では使いません。
 * プログラムの処理を小さなタスクに分割して、そのタスクをExecutorによって
 * 実行すると考えます。
 * Executorによって処理されるタスクの状態は次の４つです。
 * １：created（作成された）
 * 		サブミットされていない状態のタスクは created ステートです。
 * ２：submitted（サブミットされた）
 * 		submitまたはexecuteメソッドでタスクをサブミットします。
 * 		サブミットされても処理が開始しない場合は、通常ブロッキングキューに
 * 		入ります。 FIFO（先入れ先出し法）で処理されます。
 * 		submit された以降、メモリが割り当てられない等何らかの理由で処理がアボートする場合は、
 * 		 RejectedExecutionException が発生します。
 * ３：started (処理が開始した)
 * ４：complted (完了した)
 *
 * スレッドプールは通常 Web サーバーやデータベースサーバーなど、複数のタスクを同時に
 * 素早く処理しなければならない状況で利用されます。複数のスレッドをあらかじめ作成して
 * 待機させておき、タスクが来たら待っているスレッドにタスクを割り当てて処理を開始させる
 * 仕組みをスレッドプールと言います。
 *
 */

public class ExecutorServiceTest {

	public static void main(String[] args) {

		System.out.println("Entering main");

		ExecutorService exec = Executors.newFixedThreadPool(3);

		try{
			//タスクの実行(5個のタスクを作成)
			exec.execute(new TestThread());
			exec.execute(new TestThread());
			exec.execute(new TestThread());
			exec.execute(new TestThread());
			exec.execute(new TestThread());
		}finally{
			/**
			 * 実はシャットダウンに関するメソッドは2つある。shutdown()とshutdownNow()。
			 * shutdown()は今依頼してあるタスクが終了したら終了してくださいというぐらい話。
			 * 一方、shutdownNow()は直ちに終了せよという意味。
			 * だから、shutdown()を利用している上記の例では
			 * タスクが終了したときに終わるようになっている。
			 */
			exec.shutdown();
		}
	}

	static class TestThread extends Thread{
		@Override
		public void run(){
			//スレッド開始時にスレッド名を表示
			System.out.println(getName()+":Start");
			try{
				//１秒待機する
				Thread.sleep(1000);
			}catch(InterruptedException e){
				e.printStackTrace();
			}
			//スレッド終了時にスレッド名を表示
			System.out.println(getName()+":End");
		}
	}
}
/**
 * １秒待機するタスク「exec.execute(new TestThread())」を５回連続で実行していますが、
 * スレッドプールが３つしかない「ExecutorService exec = Executors.newFixedThreadPool(3)」ので、
 * 空きが出来るまで、新しいタスクは実行されません。
 *
 *
 */



