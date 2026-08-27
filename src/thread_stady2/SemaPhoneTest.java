package thread_stady2;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.Semaphore;

/**
 * スレッドの同時実行数を制御
 * Semaphoreは実行可能なスレッド数を制御するためのカウンターを
 * 提供します。acquire()メソッドで実行権を取得して、処理の終了後に
 * release()メソッドで実行権を解放します。
 *
 */

public class SemaPhoneTest {

	static LocalDateTime startTime = LocalDateTime.now();


	public static void main(String[] args) {
		//3スレッドまで同時に実行可能なセマフォを生成
		Semaphore semaphone = new Semaphore(4);

		//5つのスレッドを同時に開始
		new Task(semaphone).start();
		new Task(semaphone).start();
		new Task(semaphone).start();
		new Task(semaphone).start();
		new Task(semaphone).start();

	}

	private static synchronized void threadStatus(String name) {

		LocalDateTime nowTime = LocalDateTime.now();

		long localDiffSecond = ChronoUnit.SECONDS.between(nowTime, startTime);

		System.out.println(name+":"+ localDiffSecond);

	}


	public static class Task extends Thread{
		private Semaphore semaphone;

		private int waitTime = 3000;

		/**
		 * コンストラクタ
		 */
		Task(Semaphore semaphone){
			this.semaphone =semaphone;
		}

		@Override
		public void run(){
			try{

				/**
				 * セマフォを取得
				 * すでに指定されたスレッドが実行件を取得していた場合
				 * acquire()メソッドは実行中のいずれかのスレッドの処理が
				 * 完了して空きができるまでブロックします。
				 *
				 */
				semaphone.acquire();

				threadStatus(getName());

				//待機
				Thread.sleep(waitTime);


			}catch(InterruptedException e){
				e.printStackTrace();
			}finally{
				//セマフォを解放
				semaphone.release();
			}
		}
	}
}
