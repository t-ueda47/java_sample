package thread_stady2;

import java.util.concurrent.Exchanger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 *	スレッド間で相互にデータの受け渡し
 *	Exchangerはスレッドをペアにして、ペア内の要素を交換することができます。
 *	次のサンプルコードはスレッド間でインスタンスを交換するプログラムです。
 * 	Appliancesインターフェースの実装クラスであるPCクラスとTVクラスのインスタンスを交換します。
 * 	2つのスレッドにはPCインスタンスかTVインスタンスのどちらか一方を渡していますが、
 * 	exchangeメソッドによりインスタンスを交換することで、1つのスレッドで両方のインスタンスを使用しています。
 *
 */

public class ExchangerTest {

	public static void main(String[] args) {

		Exchanger<Appliances> exchanger = new Exchanger<Appliances>();

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        executorService.execute(new Task(exchanger, "A", new PC()));
        executorService.execute(new Task(exchanger, "B", new TV()));

        executorService.shutdown();

	}

	static class Task implements Runnable{

		private static final String MESSAGE_FORMAT = "%1$sさんが%2$sを使用中";

		/**
		 * Appliancesの要素をもった
		 * Exchangerのインスタンス
		 */
		private Exchanger<Appliances> exchanger;
		private String name;
		private Appliances appliances;

		/**
		 * コンストラクタ
		 * @param exchanger
		 * @param name
		 * @param appliances
		 */
		Task(Exchanger<Appliances> exchanger,String name,Appliances appliances){
			this.exchanger = exchanger;
			this.name = name;
			this.appliances = appliances;
		}


		@Override
		public void run() {
			System.out.println(String.format(MESSAGE_FORMAT, name,
                    appliances.getAppliancesName()));
			try {
	            appliances = exchanger.exchange(appliances);
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	        System.out.println(String.format(MESSAGE_FORMAT, name,
	                                         appliances.getAppliancesName()));
		}
	}

	/**
	 * アプリケーション名を返すメソッドを持った
	 * インターフェイス
	 *
	 */
	interface Appliances{
		public String getAppliancesName();
	}

	static class PC implements Appliances{
		@Override
		public String getAppliancesName() {
			return "PC";
		}
	}

	static class TV implements Appliances{

		@Override
		public String getAppliancesName() {
			return "TV";
		}
	}
}
