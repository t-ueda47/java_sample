/*********************************************************************
 *
 *
 * 		BlockingQueueを利用して２つのスレッドをコントロールする
 *
 *
 *********************************************************************/
package thread;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerConsumer {

	public static void main(String[] args) {
		//(2)はキューが保持できる要素の個数
		BlockingQueue<Integer> queue=new ArrayBlockingQueue<Integer>(2);
		Procucer procucer=new Procucer(queue);
		Consumer consumer=new Consumer(queue);
		procucer.start();
		consumer.start();
	}
}
//***************************************************************************
//数を生成してBlockingQueueに収納する
class Procucer extends Thread{

	static final int END=-1;

	BlockingQueue<Integer> queue=null;

	public Procucer(BlockingQueue<Integer> queue) {
		this.queue=queue;
	}
//------------------------------------------------------
	public void run(){

		try {
			for(int i=0;i<10;i++){

				int n=produce(i);
				queue.put(n);

			}
			queue.put(END);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
//------------------------------------------------------
	int produce(int n){
		sleepRandomly();	//ウェイト処理
		System.out.println("Producer:"+getName()+"は"+n+"を生産完了");
		return n;
	}
//------------------------------------------------------
//乱数を生成してThreadSleep
	void sleepRandomly(){

		int n=(int)(Math.random()*1000);
		//int n=1000;

		try {
			Thread.sleep(n);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
//***************************************************************************
//Producerが貯めた値を消費するクラス
class Consumer extends Thread{

	BlockingQueue<Integer> queue=null;

	public Consumer(BlockingQueue<Integer> queue) {
		this.queue=queue;
	}
//----------------------------------------------------------------
	public void run(){
		try{
			while(true){
				int n=queue.take();

				if(n==Procucer.END){
					break;
				}

				consume(n);

			}
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
//----------------------------------------------------------------
	void consume(int n){
		System.out.println("Consumer:"+getName()+"は"+n+"を消費中");
		sleepRandomly();	//ウェイト処理
	}
//----------------------------------------------------------------
//乱数を生成してThreadSleep
	void sleepRandomly(){

		int n=(int)(Math.random()*1000);
		//int n=10;

		try {
			Thread.sleep(n);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}


