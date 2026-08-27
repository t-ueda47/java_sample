package frameTestAdv;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class ReadMessage {
	static ArrayList<String> data;

	public static void main(String[] args) {
		readmess();
	}
	public static void readmess(){

		String filename="src/frameTestAdv/data.txt";

		data=new ArrayList<String>();
		try{

			//相対パスチェック用に一度設定されたパスでインスタンスを作成
			File files=new File(filename);

			//相対パスチェック。このクラスファイルの入っているパス（C:\AVANCER\）を入れる
			String path=files.getAbsolutePath();

			//正確なパスで再度インスタンス作成
			files=new File(path);

			FileInputStream file= new FileInputStream(files);

			BufferedReader reader=new BufferedReader(new InputStreamReader(file,"SJIS"));

			String line;int i=0;
			while((line=reader.readLine())!=null){
				if(line.startsWith("@") || line.startsWith("/")||line.startsWith("&")){
				}
				else{
					data.add(line);
					//System.out.println(data.get(i));
					//i++;
				}
			}
			reader.close();
		}catch(FileNotFoundException e){
			System.out.println(filename+"見つかりません");
		}catch(IOException e){
			System.out.println(e);
		}
	}
}
