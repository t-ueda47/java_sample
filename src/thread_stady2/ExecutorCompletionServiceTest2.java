package thread_stady2;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 *
 **ExecutorCompletionServiceは複数のタスクを実行して、
 * 早く終わったものから結果を取り出すことができるクラスです。
 * @author ueda
 *
 */
public class ExecutorCompletionServiceTest2 {

	public static void main(String[] args) {

		System.out.println("Entering main");

		//スレッドプールを用意します
		ExecutorService exec = Executors.newFixedThreadPool(2);

		//規定数のタスクを作成
		for(int i=1; i<=5 ;i++){
			exec.execute(new Task(i*1000));
		}

		exec.shutdown();	//新規受付を中止し、現在進行中のスレッドを終了

			try {
				//指定した時間ブロックして、時間が経っても終わらない場合は、該当スレッドにinterrupt
	            if(!exec.awaitTermination(10, TimeUnit.SECONDS)){

	            	List<Runnable> list=exec.shutdownNow();	//現在進行中だけでなく待機中のスレッドも終了させる
    				System.out.println(list.size());
	            	for(Runnable run:list){
	    				System.out.println(run.toString());
	            	}

	            }
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
            exec.shutdownNow();
        System.out.println("Exit main");
	}
}

class Task implements Runnable{

	int time;

	Task(int time){
		this.time=time;
	}

	@Override
	public void run() {

		try {
			Thread.sleep(time);
			System.out.println(time+ ":"+Thread.currentThread().getId());

		} catch (InterruptedException e) {
			//e.printStackTrace();
			System.out.println("エラー " + Thread.currentThread().getId());
		}
	}
}

