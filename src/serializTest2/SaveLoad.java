package serializTest2;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SaveLoad {

	/**
	 * オブジェクトファイルを読み込む
	 * @param fileName
	 * @return
	 */
	public Object readObject(String fileName){

		Object object=null;

		try {
			//ObjectInputStreamは直列化復元するクラス
			ObjectInputStream in=new ObjectInputStream(new FileInputStream(fileName));
			try {
				object=in.readObject();
				in.close();
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		return object;
	}

	/**
	 * オブジェクトファイルを書き込む
	 * @param fileName
	 * @param object
	 */
	public void writeObject(String fileName,Object object){

		try {
			//ファイルを開く（ObjectOutputStreamは直列化するクラス）
			ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream(fileName));
			//オブジェクトを出力する
			out.writeObject(object);
			//ファイルを閉じる
			out.close();

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
}
