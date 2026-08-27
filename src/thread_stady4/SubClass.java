package thread_stady4;

/**
 * コールバックインターフェイスを実装。
 * スレッドが終了するとcallbackMethod()が
 * 呼び出されます。
 * @author ueda
 *
 */
public class SubClass implements Runnable{

	/**	コールバックインターフェイス	*/
    private Callbacks callbacks;

    SubClass(Callbacks callbacks){
    	this.callbacks = callbacks;
    }


	@Override
	public void run() {

		//スレッド開始時にスレッド名を表示
		System.out.println("SubClass:Start");
			try {
				for(int i=0;i<5;i++){

					Thread.sleep(1000);
					System.out.println(i);
				}
				//呼び出し元のメソッドを呼び出します。
				callbacks.callbackMethod();

			} catch (InterruptedException e) {
				e.printStackTrace();
			}
	}

}
