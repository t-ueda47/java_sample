package design_pattern;

import java.util.Random;

/**
 * Balkingパターンは「オブジェクトの状態が不都合なときメソッドの実行を行わない」というパターンです。
 *
 * 誰も皿を洗っていなかったら洗います(Wash)。
 * 誰かがすでに皿を洗っていたら、洗うことはせず、洗い終わるのを待ちもせずに、別の仕事をします(Work)。
 * 仕事が終わったらまた皿洗いをしようと試みます。
 *
 * サンプルではwashingがvalatile(バラタイル)を使用してますが、
 * volatile変数は、スレッドからアクセスがあるたびに、必ず共有メモリ上の変数の値と
 * スレッドの作業コピー上の値とを一致させます。したがって必ず要求した順序で変数の値が書き換えられます。
 * 無用のトラブルを防ぐには、複数のスレッドからアクセスされる可能性のあるメンバ変数はvolatileとして
 * 宣言しておくのがよいでしょう。ただし、synchronizedブロックでのロックの開放時には、
 * 必ず作業コピーの内容は共有メモリに書き戻されますので、synchronizedブロック内からしか
 * アクセスされない変数はvolatile変数にする必要はありません。
 *
 */

public class BalkingPattern {

	/**
	 * 皿洗いクラス
	 *
	 */
	static class Dish{
		private Random random = new Random();
		//private volatile boolean washing = false;
		private boolean washing = false;

		public void wash() {
	        synchronized (this) {
	        	/**
	        	 * もしも1つのスレッドがここを実行中のときwashingはtrueです。
	        	 * このとき、他のスレッドが実行しようとすると、washingがtrueなので処理を行わずにすぐ帰ります。
	        	 * ※ここで「すぐ帰らず、busyがfalseになるまで待つ」となると、 Guarded Suspensionパターンになります。
	        	 */
	            if (washing) {
	                System.out.println("いま洗い中なので別の仕事をします : " + Thread.currentThread().getName());
	                return;
	            }
	            washing = true;
	        }
	        rawWash();
	        washing = false;
	    }

		private void rawWash() {
	        System.out.println("皿洗い開始 :" + Thread.currentThread().getName());
	        try {
	            Thread.sleep(random.nextInt(5000));
	        } catch (InterruptedException e) {
	        }
	        System.out.println("皿洗い終了 :" + Thread.currentThread().getName());
	    }

	}

	/**
	 * 皿洗いを命令するクラス
	 *
	 */
	static class Worker extends Thread{
		private Random random = new Random();
	    private Dish dish;
	    public Worker(Dish dish) {
	        this.dish = dish;
	    }
	    public void run() {
	        while (true) {
	            System.out.println("皿を洗ってください : " + Thread.currentThread().getName());
	            dish.wash();
	            try {
	                Thread.sleep(random.nextInt(5000));
	            } catch (InterruptedException e) {
	            }
	        }
	    }
	}

	public static void main(String[] args) {
		Dish dish = new Dish();
        new Worker(dish).start();
        new Worker(dish).start();
	}

}
