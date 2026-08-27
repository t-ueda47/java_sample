package thread_stady2;

import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * ここでは【Lockによる排他処理】と【CountDownLatchによる待ち合わせ】を
 * 使用した実験を行います。
 *
 * 【CountDownLatchによる待ち合わせ】
 *	CountDownLatchは、指定カウントが０になるまでスレッドの実行をブロックするユーティリティ。
 *
 * 【Lockによる排他処理】
 * synchronizedによるオブジェクトのロックのほかに、
 * Lockインターフェースを利用し、より柔軟な排他制御を行うことができます。
 * Lockインターフェースを実装するクラスにはReentrantLockなどがあります。
 * lockメソッドによりロックを取得し、unlockメソッドによりロックを開放します。
 * 通常はlockメソッドの実行直後にtryブロックを続け、
 * finallyブロックでunlockメソッドを実行します。
 *
 */
public class Lock_CountDownTest {

	public static void main(String[] args) {

		//待ち合わせをするスレッド数を指定
		CountDownLatch mLatch = new CountDownLatch(4);

		//偶数・奇数を収納する２つのListを持つクラス
		NumberList number = new NumberList();

		//４つのスレッドを動かします
		CountDownTask task1 = new CountDownTask(number, (1 + new Random().nextInt(100)), mLatch);
		task1.start();

		CountDownTask task2 = new CountDownTask(number, (1 + new Random().nextInt(100)), mLatch);
		task2.start();

		CountDownTask task3 = new CountDownTask(number, (1 + new Random().nextInt(100)), mLatch);
		task3.start();

		CountDownTask task4 = new CountDownTask(number, (1 + new Random().nextInt(100)), mLatch);
		task4.start();

		//ＵＩスレッドも動かします
		UiTask uiTask = new UiTask(mLatch, number);
		uiTask.start();

	}
}

/**
 * メインとは別にＵＩでの描画を行うと仮定したスレッドを用意
 * ここでは４つのスレッドが終了するまで待機させておき、
 * 終了すればList内に収納された数字を表示させます
 *
 */
class UiTask extends Thread {

	CountDownLatch mLatch;
	NumberList number;

	UiTask(CountDownLatch mLatch, NumberList number) {
		this.mLatch = mLatch;
		this.number = number;
	}

	@Override
	public void run() {

		//スレッド開始時にスレッド名を表示
		System.out.println("UiTask:Start");
		try {
			/**４つのスレッドが終了するまで（countDownメソッドが叩かれるまで）
			 * このスレッドは待機状態になります。
			 */
			mLatch.await();

		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		//スレッド終了時にスレッド名を表示
		System.out.println("UiTask:End");

		//偶数表示
		number.evenNumberList.forEach(System.out::println);

		//奇数表示
		number.oddNumberList.forEach(System.out::println);

	}
}

/**
 * スレッドクラス(NumberListクラスの２つのListに数値を入れていきます)
 * @author ueda
 *
 */
class CountDownTask extends Thread {

	int number;
	NumberList numberList;
	CountDownLatch mLatch;

	CountDownTask(NumberList numberList, int number, CountDownLatch mLatch) {
		this.number = number;
		this.numberList = numberList;
		this.mLatch = mLatch;
	}

	@Override
	public void run() {

		//NumberListクラスに数値を送ります
		numberList.add(number);

		//スレッド開始時にスレッド名を表示
		System.out.println(getName() + ":Start");
		try {
			//１秒待機する
			Thread.sleep(100 * number);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		//カウントダウン
		mLatch.countDown();

		//スレッド終了時にスレッド名を表示
		System.out.println(getName() + ":End");
	}
}

/**
 * NumberListクラスは複数のスレッドから数値が
 * 追加されることを想定しています。数値の追加にはaddメソッドを実行します。
 * 引数の数値が奇数ならaddOddメソッドを実行し、偶数ならaddEvenメソッドを実行し、
 * 奇数と偶数を別々のリストに格納します。
 * これらのメソッドは複数のスレッドから実行される可能性があるので、
 * リストに対する数値の追加操作には排他制御が必要です。
 *
 */
class NumberList {

	/** 奇数を収納*/
	List<Integer> oddNumberList = new LinkedList<Integer>();
	/** 偶数を収納*/
	List<Integer> evenNumberList = new LinkedList<Integer>();
	/** Lockのインスタンス*/
	private Lock oddLock = new ReentrantLock();
	/** Lockのインスタンス*/
	private Lock evenLock = new ReentrantLock();

	/**
	 * 数字を奇数か偶数か判別する
	 */
	public void add(int number) {
		if (Math.abs(number % 2) == 1) {
			//数値が奇数の場合
			addOdd(number);
		} else {
			//数値が偶数の場合
			addEven(number);
		}
	}

	/**
	 * 数値が奇数の場合、Lockを使った排他処理
	 * @param number
	 */
	private void addOdd(int number) {
		oddLock.lock();
		try {
			oddNumberList.add(number);
		} finally {
			oddLock.unlock();
		}
	}

	/**
	 * 数値が偶数の場合、Lockを使った排他処理
	 * @param number
	 */
	private void addEven(int number) {
		evenLock.lock();
		try {
			evenNumberList.add(number);
		} finally {
			evenLock.unlock();
		}
	}
}
