package thread_stady5;

import java.util.concurrent.LinkedBlockingQueue;

/**
 * Queをコントロールするクラス
 * LinkedBlockingQueue<T>をインスタンスに持つ
 * スレッドはLinkedBlockingQueue<T>を直接使わずに
 * このクラスのインスタンスを通じて、takeとputを行う。
 *
 */

public class QueControlTask<T> {
	LinkedBlockingQueue<T> linkedBlockingQueue;

	/**
	 * BlockingQueのインスタンスを生成
	 * @param threadAmount
	 */
	void makeLinkedBlickingQueInstance(int threadAmount){
		linkedBlockingQueue = new LinkedBlockingQueue<T>(threadAmount);
	}

	public LinkedBlockingQueue<T> getLinkedBlockingQueue() {
		return linkedBlockingQueue;
	}

	public void setLinkedBlockingQueue(LinkedBlockingQueue<T> linkedBlockingQueue) {
		this.linkedBlockingQueue = linkedBlockingQueue;
	}


}
