package design_pattern;

/**
 * Future(フューチャー)パターン。
 * あるメソッドを呼び出すとします。 もしもオブジェクトが、そのメソッドを実行できる状態なら実行します。
 * でも、実行できない状態なら、将来実行できる状態になるまで待つようにしたいとします。
 * その時に使えるのがこのFutureパターンです。 futureは「未来」という意味です。
 * もう少し正確にお話しましょう。 単にあるクラスに「実行できる状態になるまで待つ」
 * という機能を入れるわけではありません。すでに存在しているクラスに一皮かぶせて、
 * 「実行できる状態になるまで待てるような機能を追加する」 というのがFutureパターンです。
 *
 *
 */
public class FuturePattern extends Thread{

	/**
	 * このインタフェースはFuturePrinterとRealPrinterを同一視するためのものです
	 *
	 */
	interface Printer{
		public abstract void print(String s);
	}

	/**
	 *	文字列を出力するクラス
	 *	処理のメインとなるメソッドを持っています
	 *
	 */
	static class RealPrinter implements Printer{
		@Override
		public void print(String s) {
            System.out.println("\tRealPrinter prints \"" + s + "\"");
		}
	}

	/**
	 * このクラスはnullでないprinterインスタンスが来るまで
	 * ウェイト処理をするクラス。
	 *
	 */
	static class FuturePrinter implements Printer{
		private Printer printer;

		@Override
		public synchronized void print(String s) {
			while(printer == null){
				try{
		            System.out.println("\tIn FuturePrinterの処理一時停止:wait");
		            wait();
				}catch(InterruptedException e){

				}
				System.out.println("\tIn FuturePrinterの処理再開: printing start.");

				try{
					/**
					 * printerインスタンスがnullの場合は例外が発生。
					 * 記述的にはPrinterインターフェイスのprint()メソッドを呼んでいるが、
					 * Printerクラスはインターフェイスなので、このままでは意味をなさず
					 * Printerインターフェイスを実装した子クラスの(ここではRealPrint)
					 * インスタンスが来ることを期待している。
					 * なので実際に働くのは、RealPrintクラスのprint()メソッドである
					 *
					 */
					printer.print(s);
				}catch(NullPointerException e){
					System.out.println("\tprinterはnullです。whileに戻ります");
					//return;
				}
			}

		}
		/**
		 * 他のクラスからインスタンスをもらって、
		 * ウェイト処理を解くが、ここではprinterインスタンスがnullか否かを
		 * チェックしていないので、もしnullの場合は、
		 * print()メソッドの方でwhile処理が生き続ける
		 *
		 */
		public synchronized void setPrinter(Printer printer) {
	        this.printer = printer;
	        notifyAll();
	    }
	}

	/**
	 * タスク処理
	 * FuturePrinterのインスタンスをもらって、
	 * そのインスタンスでsetPrinter(Printer printer)メソッドを所定時間後に起動されている。
	 * そのメソッドはインスタンスを渡すだけだが、
	 * 渡された側では、そのインスタンス（ここではrealPrinter）がnullか否かで時間が経過したことを知る
	 *
	 */
	static class Task extends Thread{
		private FuturePrinter printer;
		private RealPrinter realPrinter;

		Task(FuturePrinter printer,RealPrinter realPrinter){
			this.printer = printer;
			this.realPrinter = realPrinter;
		}

		@Override
		public void run() {
			System.out.println(Thread.currentThread().getName() + " スレッドスタート：１秒後に処理");

			try {
	            Thread.sleep(1000);
	        } catch (InterruptedException e) {
	        }

			System.out.println(Thread.currentThread().getName() + " RealPrinterのインスタンスを渡します.");
			//printer.setPrinter(new RealPrinter());
			printer.setPrinter(realPrinter);
		}
	}

	/**
	 * メイン処理
	 * タスクを走らせて、文字列を出力クラスFuturePrinterを使って文字を出力します。
	 *
	 */
	public static void main(String[] args) {

		FuturePrinter printer1 = new FuturePrinter();

		new Task(printer1,new RealPrinter()).start();

		System.out.println(Thread.currentThread().getName() + " 処理開始");

		printer1.print("Hello, world (1)");

	}

}
