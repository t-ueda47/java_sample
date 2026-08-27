package generics;

/**
 * extendsを使ったジェネリクスなクラス
 */

public class ClassOfGenericsExtends {

	/**
	 * ジェネリックなクラスを定義します。
	 * 継承クラスはBaseクラスを指定します。
	 * @param <T>
	 * ここでのTは、Baseを継承した特定のクラスを指す
	 *
	 */
	private static class Example <T extends Base>{
		private T param;

		//getterメソッド
		public T getParam() {
			return param;
		}

		//setterメソッド
		public void setParam(T param) {
			this.param = param;
		}


	}

	/**
	 * ジェネリックで指定されるextendsクラス
	 * @param args
	 */
	private static abstract class Base{
		public String baseParam;
	}

	/**
	 * Baseを継承したクラス１
	 */
	private static class Abase extends Base{

	}

	/**
	 *
	 * Baseを継承したクラス２
	 *
	 */
	private static class Bbase extends Base{

	}

	/**
	 * メイン処理
	 * @param args
	 */
	public static void main(String[] args) {

		//Abaseの生成
		Abase aClass = new Abase();
		aClass.baseParam = "これはAbaseクラスの変数";

		//ジェネリックにAbaseを指定
		Example<Abase> aExample = new Example<Abase>();
		aExample.setParam(aClass);
		System.out.println(aExample.getParam().baseParam);

		//Bbaseの生成
		Bbase bClass = new Bbase();
		bClass.baseParam = "これはBbaseクラスの変数";

		//ジェネリックにBbaseを指定
		Example<Bbase> bExample = new Example<Bbase>();
		bExample.setParam(bClass );
		System.out.println(bExample.getParam().baseParam);

	}
}