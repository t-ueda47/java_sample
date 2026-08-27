package thread_stady4;

/**
 * CallbacktestをRunnableで実装したバージョン
 * @author ueda
 *
 */

public class CallbackTest2 {

	public static void main(String[] args) {

		new MainStart2().doThread();
	}

}

class MainStart2 implements MyClass2.MyClassCallbacks2 {

	public void doThread(){

		MyClass2 myClass =new MyClass2();

		myClass.setCallbacks2(this);

		Thread thread = new Thread(myClass);

		thread.start();

	}


	@Override
	public void callbackMethod() {
		System.out.println("MyClass終了!");
	}

}



