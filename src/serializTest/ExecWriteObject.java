package serializTest;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class ExecWriteObject {

	public static void main(String[] args) {
		Person taroh=new Person("太郎","木村",19);

		try {
			//ファイルを開く
			ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream("dog.ser"));
			//オブジェクトを出力する
			out.writeObject(taroh);
			//ファイルを閉じる
			out.close();

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}


	}

}
