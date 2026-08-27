package thread_stady7;

import java.util.concurrent.CountDownLatch;


/**
 *
 * Queuをコントロールするクラス「WaitQueuControllTask」を作成。
 * そこに起動するスレッドの要素を入れる。
 * Queuのチェックを行うのを各スレッドで行うのでなく、
 * Queuのチェックを行うのを「AskMove」スレッドで行い、
 * コールバックにてチェック終了を各スレッドに通達する。
 *
 * @author ueda
 *
 */
public class MainClass {
	public static Chara1QueuControllTask waitQueuControlltask;

	public static void main(String[] args) {

		//待ち合わせをするスレッド数を指定
		CountDownLatch mLatch = new CountDownLatch(3);

		//スレッドの起動
		FadeInChara2 fadeInChara2 = new FadeInChara2("FadeInChara2",mLatch);
		Thread fadeInThChara2 = new Thread(fadeInChara2);
		fadeInThChara2.start();

		FadeInChara1 fadeInChara1 = new FadeInChara1("FadeInChara1",mLatch);
		Thread fadeInThChara1 = new Thread(fadeInChara1);
		fadeInThChara1.start();

		Message message = new Message("Msg1",mLatch);
		Thread messageTh = new Thread(message);
		messageTh.start();

		//waitスレッド＋上の処理が終了するまで

		WaitTask waitTask = new WaitTask(1000,mLatch);
		Thread waitTh = new Thread(waitTask);
		waitTh.start();

		//----------------------------------------------------------------
		FadeOutChara1 fadeOutChara1 = new FadeOutChara1("FadeOutChara1",mLatch);
		Thread fadeOutThChara1 = new Thread(fadeOutChara1);
		fadeOutThChara1.start();

		Message message2 = new Message("Msg2",mLatch);
		Thread messageTh2 = new Thread(message2);
		messageTh2.start();

		FadeOutChara2 fadeOutChara2 = new FadeOutChara2("FadeOutChara2",mLatch);
		Thread fadeOutThChara2 = new Thread(fadeOutChara2);
		fadeOutThChara2.start();


		//----------------------------------------------------------------

	}

}
