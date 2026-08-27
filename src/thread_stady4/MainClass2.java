package thread_stady4;

/**
 * コールバックインターフェイスを使用。
 * スレッドが終了すると、呼び出し元の
 * コールバックで定義したメソッドが走ります。
 * @author ueda
 *
 */

public class MainClass2 {

	static SubClass subClass;

	public static void main(String[] args) {

		/*
		subClass=new SubClass(new Callbacks(){

			@Override
			public void callbackMethod() {
				System.out.println("MyClass2終了");
			}

		});
		*/

		subClass = new SubClass(() -> {

			System.out.println("MyClass2終了");

		});


		Thread thread = new Thread(subClass);
		thread.start();

	}

}

