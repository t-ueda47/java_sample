package thread_stady10;

import java.util.concurrent.CountDownLatch;



/**
 *
 * @author ueda
 *
 */
public class FadeOutChara2 extends CheckQueu implements Runnable{


	FadeOutChara2(String queuName,boolean noWait,CountDownLatch countDownLatch){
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

