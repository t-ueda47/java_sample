package thread_stady4;

/**
 * コールバックインターフェイスを使用。
 * スレッドが終了すると、呼び出し元の
 * コールバックで定義したメソッドが走ります。
 * @author ueda
 *
 */

public class CallbackTest {

	public static void main(String[] args) {

		new MainStart().doThread();
	}

}

class MainStart implements MyClass.MyClassCallbacks {

	public void doThread(){
		MyClass myClass =new MyClass();
		myClass.setCallbacks(this);
		myClass.start();
	}

	@Override
	public void callbackMethod() {
		System.out.println("MyClass終了");
	}

}



