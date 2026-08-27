package thread_stady2;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/**
 * ExecutorCompletionServiceは複数のタスクを実行して、
 * 早く終わったものから結果を取り出すことができるクラスです。
 *
 * @author ueda
 *
 */
public class ExecutorCompletionServiceTest {

	public static void main(String[] args) {

		//スレッドプールを用意します
		ExecutorService pool = Executors.newFixedThreadPool(3);

		//ExecutorServiceをExecutorCompletionServiceに渡します。
		ExecutorCompletionService<String> ecService = new ExecutorCompletionService<String>(pool);

		int taskCount = 4;
        ecService.submit(new Task(1000));
        ecService.submit(new Task(2000));
        ecService.submit(new Task(3000));
        ecService.submit(new Task(4000));

        /**
         * 注意が必要なのが「タスクの数だけforループする」ということです。
         * takeメソッドは実行タスクがなくても延々とタスク完了を待ち続けます。
         * taskCountの値を5に変えてみてください。延々とプログラムが終わらなくなります
         */
        for(int i=0; i<taskCount; ++i){
            try {
            	/**
            	 * takeメソッドは『次のタスクが完了するまで待機し、
            	 * タスクが完了するとFutureを返す』という動作を行ってくれます。
            	 * takeをタスクの数だけforループするだけで早く終わったタスクから
            	 * 後処理が行えます。
            	 */
                Future<String> task = ecService.take();

                /**
                 * Future.getメソッドでタスクの完了と同時に結果が返ってきます。
                 * 返ってくる内容は、call()メソッドのreturn値です。
                 *
                 */
                String result = task.get();

                System.out.println(result);
            } catch (InterruptedException e) {
                e.printStackTrace();
            } catch (ExecutionException e) {
                e.printStackTrace();
            }
        }
        pool.shutdown();	//現在進行中のスレッドを終わらせる
        try {
            if(!pool.awaitTermination(10, TimeUnit.SECONDS)){
                pool.shutdownNow();	//現在進行中だけでなく待機中のスレッドも終了させる
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
            pool.shutdownNow();
        }
	}

	/**
	 * 実行結果を返すタスク
	 * @author ueda
	 *
	 */
	public static class Task implements Callable<String>{

		long sleepTime;

		/**
		 * コンストラクタ
		 * @param sleepTime
		 */
		public Task(long sleepTime){
			this.sleepTime = sleepTime;
		}

		@Override
		public String call() throws Exception {
			Thread.sleep(sleepTime);
			return Thread.currentThread().getId()+":"+
					sleepTime + "ミリ秒待機しました。";
		}
	}


}
