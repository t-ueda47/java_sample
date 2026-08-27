package thread_stady2;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
*
**ExecutorCompletionServiceは複数のタスクを実行して、
* 早く終わったものから結果を取り出すことができるクラスです。
* @author ueda
*
*/
public class ExecutorCompletionServiceTest3 {

	public static void main(String[] args) {

		//スレッドプールを用意します
		ExecutorService exesutorService = Executors.newFixedThreadPool(2);

		System.out.println("Tasks start !");

		for (int i = 0; i < 3; i++) {

			/*
			 * 非同期計算のためのインターフェイス。
			 * 計算が完了したかどうかをチェックし、計算を待機し、
			 * 計算結果を取得するためのメソッドが提供される。
			 *
			 */
			Future<Integer> future = null;

			try {
				/*
				 * タスク（Runnable、Callableインターフェイスの実装クラス）を
				 * 登録する。Futureオブジェクトを返す。
				 */
				future = exesutorService.submit(new Task("Task" + i));

				/*
				 * 必要に応じて、計算が完了するまで待機し、その後結果を取得する。
				 * ただし、返り値を取得する場合はタスクスレッドが終了するまで
				 * 親スレッド（ExecutorService.submitを呼び出すスレッド）は
				 * 待機することになるので注意が必要。
				 *
				 * ※この実装では「Future.get」を実行しているため、
				 * Taskが終了するまで親スレッド（Mainスレッド）は待つことになる。
				 *
				 *
				 */
				System.out.println(future.get() + "tasks success !");

			} catch (Exception e) {
				System.out.println("Exception occured !");

				//このタスクの実行の取消を試みる
				future.cancel(true);
			}
		}
		System.out.println("Sending tasks finish !");

		//新規受付を中止し、現在進行中のスレッドを終了
		exesutorService.shutdown();

		//現在進行中だけでなく待機中のスレッドも終了させる
		//exesutorService.shutdownNow();

		System.out.println("ExecutorService shutdown.");

	}

	/**
	 * 実行結果を返すタスク
	 *
	 * @author ueda
	 *
	 */
	public static class Task implements Callable<Integer> {

		private String name;

		public Task(String name) {
			this.name = name;
		}

		@Override
		public Integer call() throws Exception {
			int successTask = 0;

			for (int i = 0; i < 3; i++) {
				System.out.println(this.name + " execute subTask" + i + ".");
				try {
					successTask++;
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}

			return successTask++;
		}
	}
}
