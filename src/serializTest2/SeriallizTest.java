package serializTest2;

public class SeriallizTest {

	public static void main(String[] args) {
		SaveLoad saveLoad=new SaveLoad();

		//---------------------------------------------------------
		//データクラスのインスタンス化
		PersonData data=new PersonData();

		//セッターメソッドを使ってデータをセットする
		data.setName("山田");
		data.setAge(22);

		//---------------------------------------------------------
		//クラスファイルの書き込み
		saveLoad.writeObject("person_data.ser", data);

		//---------------------------------------------------------
		//クラスファイルの読み込み。読み込んだファイルは所定のクラスでキャストする。
		data=(PersonData) saveLoad.readObject("person_data.ser");

		//ゲッターメソッドを使ってデータを読み取る
		System.out.println(data.getName());
		System.out.println(data.getAge());

	}

}
