package generics;

/**
 * ジェネリックなクラスを作成
 * @author ueda
 *
 */

public class ClassOfGenerics {

	/**
	 * 内部クラスにジェネリックなクラスを定義
	 * @author ueda
	 * @param <T>
	 */
	private static class Example<T>{
		private T param;


		//getterメソッド
		public T getParam() {
			return param;
		}

		//setterメソッド
		public void setParam(T param) {

			//引数の型チェック
			if(param instanceof String) {
				System.out.println("文字列");
			}

			this.param = param;
		}

	}

	/**
	 * メイン処理
	 * @param args
	 */
	public static void main(String[] args) {

		//ジェネリックにStringを指定
		Example<String> strExample = new Example<String>();
		strExample.setParam("テスト");


		System.out.println("ジェネリクスな型にStringを指定した結果:"+strExample.getParam());

		//ジェネリックにIntegerを指定
		Example<Integer> intExample = new Example<Integer>();
		intExample.setParam(1);

		System.out.println("ジェネリクスな型にIntegerを指定した結果:"+intExample.getParam());




	}

}
