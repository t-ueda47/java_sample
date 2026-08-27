package thread_stady10;

import java.util.concurrent.LinkedBlockingQueue;

/**
 * Queをコントロールするクラス
 * LinkedBlockingQueue<T>をインスタンスに持つ
 * スレッドはLinkedBlockingQueue<T>を直接使わずに
 * このクラスのインスタンスを通じて、takeとputを行う。
 *
 */

public class QueControl<T> {
	LinkedBlockingQueue<T> linkedBlockingQueue;

	/**
	 * BlockingQueのインスタンスを生成(容量を決める)
	 * @param threadAmount
	 */
	void makeLinkedBlickingQueInstance(int threadAmount){
		linkedBlockingQueue = new LinkedBlockingQueue<T>(threadAmount);
	}

	/**
	 * BlockingQueのインスタンスを生成(容量を決めない)
	 */
	void makeLinkedBlickingQueInstance(){
		linkedBlockingQueue = new LinkedBlockingQueue<T>();
	}


	public LinkedBlockingQueue<T> getLinkedBlockingQueue() {
		return linkedBlockingQueue;
	}

	public void setLinkedBlockingQueue(LinkedBlockingQueue<T> linkedBlockingQueue) {
		this.linkedBlockingQueue = linkedBlockingQueue;
	}


}
