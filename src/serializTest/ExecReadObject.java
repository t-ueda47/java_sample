package serializTest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class ExecReadObject {

	public static void main(String[] args) {
		ObjectInputStream in;

		try {
			in=new ObjectInputStream(new FileInputStream("dog.ser"));
			try {
				Person taroh=(Person)(in.readObject());
				System.out.println("名前＝"+taroh.getName());
				System.out.println("苗字＝"+taroh.getMyozi());
				System.out.println("年齢＝"+taroh.getAge());
				in.close();
			} catch (ClassNotFoundException e) {
				// TODO 自動生成された catch ブロック
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			// TODO 自動生成された catch ブロック
			e.printStackTrace();
		} catch (IOException e) {
			// TODO 自動生成された catch ブロック
			e.printStackTrace();
		}



	}

}
