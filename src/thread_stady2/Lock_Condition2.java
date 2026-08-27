package thread_stady2;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Lock_Condition2 {

	static MyBlockingQueue<String> myBlockingQueue = new MyBlockingQueue<String>(5);

	public static void main(String[] args) {

		//キューに数字を入れるタスク
		new Thread(new Runnable(){
			@Override
			public void run() {
				for(int i=0;i<10;i++){
					try {

						myBlockingQueue.put(i+"");

						//キューに入れた数字
						System.out.println("input:"+i);

					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			}
		}).start();

		//キューから数字を出すタスク
		new Thread(new Runnable(){
			@Override
			public void run() {
				for(int i=0;i<10;i++){
					try {

						Thread.sleep(500);

						String name =myBlockingQueue.take();

						//キューから取り出した数字
						System.out.println("take:"+ name);

					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			}
		}).start();
	}
}

class MyBlockingQueue<E> {
	public Queue<E> queue = new LinkedList<E>();
	private int capacity;
	private Lock lock = new ReentrantLock();
	private Condition putCondition = lock.newCondition();
	private Condition takeCondition = lock.newCondition();

	public MyBlockingQueue(int capacity) {
		this.capacity = capacity;
	}

	public void put(E e) throws InterruptedException {
		lock.lock();
		try {
			//キューのサイズが設定値以上
			while (queue.size() >= capacity) {
				putCondition.await();	//wait
			}
			queue.offer(e);
			takeCondition.signal();
		} finally {
			lock.unlock();
		}
	}

	public E take() throws InterruptedException {
		E e = null;
		lock.lock();
		try {
			//キューが空の間
			while (queue.isEmpty()) {
				takeCondition.await();	//wait
			}
			e = queue.poll();
			putCondition.signal();
		} finally {
			lock.unlock();
		}
		return e;
	}

}
