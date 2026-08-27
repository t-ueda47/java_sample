package thread_stady10;

import java.util.concurrent.CountDownLatch;


public class CheckQueu {

	/**	各種スレッドの順番をコントロールするキュー	*/
	ThreadQueuControl threadQueuControl = ThreadQueuControl.getInstance();

	/**	スレッドに一意に振られたキューの名前	*/
	String queuName;

	boolean noWait;

	/**	スレッドの待ち合わせ	*/
	private CountDownLatch countDownLatch;

	/**
	 * コンストラクター
	 * @param queuName
	 * @param noWait
	 * @param countDownLatch
	 */
	CheckQueu(String queuName, boolean noWait,CountDownLatch countDownLatch) {
		this.queuName = queuName;
		this.noWait = noWait;
		this.countDownLatch = countDownLatch;
	}

	/**
	 * WaitTaskクラス用コンストラクター
	 * @param queuName
	 */
	CheckQueu(String queuName,CountDownLatch countDownLatch) {
		this.queuName = queuName;
		this.countDownLatch = countDownLatch;
	}


	/**
	 * Queuチェック
	 */
	public void checkFrontQueu() {
		// Queuの先頭に該当要素が見つかるまでループ
		while (!threadQueuControl.getQueControl().linkedBlockingQueue.peek().equals(queuName)) {
		}

		//次のスレッドがこのスレッドを待たなくて良いか否か
		if (noWait) {
			try {
				//待たなくて良い場合には現スレッドのキューを削除
				threadQueuControl.getQueControl().linkedBlockingQueue.take();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		System.out.println(queuName + "スタート");

	}

	/**
	 * 処理終了時
	 * Queuの取り出し/カウントダウンランチのセット
	 */
	public void endProcess() {
		//trueの場合には現スレッドのキューはすでに削除済なのでスルーする
		if(noWait){

		}else{
			try {
				//キューを取り出す
				threadQueuControl.getQueControl().linkedBlockingQueue.take();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		//カウントダウン
		countDownLatch.countDown();

		noWait = false;
	}

	/**
	 * 処理終了時2
	 * Queuの取り出し/カウントダウンランチのセット
	 */
	public void endProcess2() {

		try {
			//キューを取り出す
			threadQueuControl.getQueControl().linkedBlockingQueue.take();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		//カウントダウン
		countDownLatch.countDown();

	}

}
