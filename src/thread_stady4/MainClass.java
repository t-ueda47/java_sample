package thread_stady4;

/**
 * CallbackTest3のimplements版
 * @author ueda
 *
 */

public class MainClass implements Callbacks {

	public static SubClass subClass;

	//Callbackのインスタンスを返すためのコンストラクター
	MainClass(){
		subClass = new SubClass(this);

	}

	public static void main(String[] args) {

		//コンストラクターを走らせ、Callbacksのインスタンスをフィールドに設置
		new MainClass();
		Thread thread = new Thread(subClass);
		thread.start();

	}

	//コールバック処理
	@Override
	public void callbackMethod() {
		System.out.println("MyClass終了");

	}

}

