/*********************************************************************
 *
 *
 * 		BlockingQueueを利用して２つのスレッドをコントロールする
 * 		NOとOKを生産するスレッドA。OKの文字列だけを消費するスレッドB
 * 		プールには１つしか貯められないのでOKが出るまでスレッドBはウェイトする。
 *
 *
 *********************************************************************/
package thread;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerConsumer2 {

	public static void main(String[] args) {
		//(3)はキューが保持できる要素の個数
		BlockingQueue<String> queue=new ArrayBlockingQueue<String>(1);
		Procucer2 procucer=new Procucer2(queue);
		Consumer2 consumer=new Consumer2(queue);
		procucer.start();
		consumer.start();
	}
}
//***************************************************************************
//数を生成してBlockingQueueに収納する
class Procucer2 extends Thread{

	static String[] str={"NO(1)","NO(2)","OK(3)","NO(4)","OK(5)","NO(6)","OK(7)","NO(8)","NO(9)","END"};

	BlockingQueue<String> queue=null;

	public Procucer2(BlockingQueue<String> queue) {
		this.queue=queue;
	}
//------------------------------------------------------
	public void run(){

		try {
			for(int i=0;i<str.length;i++){

				String n=produce(str[i]);
				queue.put(n);

			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
//------------------------------------------------------
	String produce(String str2){
		sleepRandomly();	//ウェイト処理にジャンプ
		System.out.println("Producer:"+getName()+"は"+str2+"を生産完了");
		return str2;
	}
//------------------------------------------------------
//乱数を生成してThreadSleep
	void sleepRandomly(){

		int n=10;

		try {
			Thread.sleep(n);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
//***************************************************************************
//Producerが貯めた値を消費するクラス
class Consumer2 extends Thread{

	BlockingQueue<String> queue=null;

	public Consumer2(BlockingQueue<String> queue) {
		this.queue=queue;
	}

//----------------------------------------------------------------
	public void run(){
		try{
			while(true){
				String str=queue.take();	//要素の取り出し（削除）
				if(str.indexOf("OK")!=-1){
					consume(str);
				}else if(str.equals("END")){
					break;
				}
			}
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("終了");
	}
//----------------------------------------------------------------
	void consume(String n){
		System.out.println("Consumer:"+getName()+"は"+n+"を消費中");
		sleepRandomly();	//ウェイト処理
	}
//----------------------------------------------------------------
//乱数を生成してThreadSleep
	void sleepRandomly(){

		int n=100;

		try {
			Thread.sleep(n);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}


