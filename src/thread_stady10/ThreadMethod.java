package thread_stady10;

import java.util.concurrent.CountDownLatch;

/**
 *
 * 使用するスレッドをひとまとめにしたクラス
 * @author ueda
 *
 */
public class ThreadMethod {

	/**	キャラ１のフェードインスレッド	*/
	static Thread fadeInThChara1;

	/**	キャラ２のフェードインスレッド	*/
	static Thread fadeInThChara2;

	/**	キャラ１のフェードアウトスレッド	*/
	static Thread fadeOutThChara1;

	/**	キャラ２のフェードアウトスレッド	*/
	static Thread fadeOutThChara2;

	/**	処理待ちウェイトのスレッド	*/
	static Thread waitTh;

	/**	キューのセットとスレッド群を動かすキューのスレッド	*/
	static Thread mainQueuTh;

	/**
	 * キャラ１のフェードインスレッド
	 * @param queuName
	 * @param noWait
	 * @param countDownLatch
	 */
	public static void fadeInChara1(String queuName,boolean noWait,CountDownLatch countDownLatch){
		FadeInChara1 fadeInChara1 = new FadeInChara1(queuName,noWait,countDownLatch);
		fadeInThChara1 = new Thread(fadeInChara1);
		fadeInThChara1.start();
	}

	/**
	 * キャラ２のフェードインスレッド
	 * @param queuName
	 * @param noWait
	 * @param countDownLatch
	 */
	public static void fadeInChara2(String queuName,boolean noWait,CountDownLatch countDownLatch){
		FadeInChara2 fadeInChara2 = new FadeInChara2(queuName,noWait,countDownLatch);
		fadeInThChara2 = new Thread(fadeInChara2);
		fadeInThChara2.start();
	}

	/**
	 * キャラ１のフェードアウトスレッド
	 * @param queuName
	 * @param noWait
	 * @param countDownLatch
	 */
	public static void fadeOutChara1(String queuName,boolean noWait,CountDownLatch countDownLatch){
		FadeOutChara1 fadeOutChara1 = new FadeOutChara1(queuName,noWait,countDownLatch);
		fadeOutThChara1 = new Thread(fadeOutChara1);
		fadeOutThChara1.start();
	}

	/**
	 * キャラ２のフェードアウトスレッド
	 * @param queuName
	 * @param noWait
	 * @param countDownLatch
	 */
	public static void fadeOutChara2(String queuName,boolean noWait,CountDownLatch countDownLatch){
		FadeOutChara1 fadeOutChara1 = new FadeOutChara1(queuName,noWait,countDownLatch);
		fadeOutThChara1 = new Thread(fadeOutChara1);
		fadeOutThChara1.start();
	}

	/**
	 * 処理待ちのスレッド
	 * @param queuName
	 * @param noWait
	 * @param countDownLatch
	 */
	public static void waitTask(String queuName,int time,CountDownLatch countDownLatch){
		WaitTask waitTask = new WaitTask(queuName,time,countDownLatch);
		waitTh = new Thread(waitTask);
		waitTh.start();
	}

	/**
	 * キューのセットとスレッド群を動かすキューのスレッド
	 */
	public static void mainThreadStart(){
		MainControlThread threadControl = new MainControlThread();
		mainQueuTh = new Thread(threadControl);
		mainQueuTh.start();
	}

}
