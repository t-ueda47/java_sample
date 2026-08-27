package reflection;
import java.lang.reflect.Method;

public class ReflectionTest {

	public static void main(String[] args) {

		//クラス、メソッドを文字列で指定（クラスにはパッケージ名が必要）
		String strClass = "reflection.TestClass";
		String strMethod1 = "setStr";
		String strMethod2 = "getStr";

		//テスト用の変数
		String str1 = "test";


		//リフレクション
		try {

			//クラスの取得
			Class<?> classTest = Class.forName(strClass);
			//インスタンスの生成
			Object myObj = classTest.newInstance();
			//メソッド（setStr）の取得
			Method method = classTest.getMethod(strMethod1, String.class);
			//メソッド（setStr）の実行
			method.invoke(myObj, str1);
			//メソッド（getStr）の取得
			method = classTest.getMethod(strMethod2);

			//メソッド（getStr）の実行
			System.out.println(method.invoke(myObj));

		}catch(ReflectiveOperationException e) {
			e.printStackTrace();
		}
	}
}


