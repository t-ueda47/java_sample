/**
 * 		『テキストデータの読み込み』
 *
 ********************************************************************/
package message_put2.data;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;


public class Readline{

	//絶対パス指定
	//private final String filename="C:/Android/indigo/work/JavaTest0/src/message_put2/data/msg.txt";		//ファイル名

	private String file="D:/java関係/JavaSample/src/message_put2/data/msg.txt";

	public Map<String,String> message;

	public void readText(){

		message=new HashMap<String,String>();

		try{

			//相対パスチェック用に一度設定されたパスでインスタンスを作成
			File files=new File(file);

			//相対パスチェック。このクラスファイルの入っているパス（C:\AVANCER\）を入れる
			String path=files.getAbsolutePath();

			//正確なパスで再度インスタンス作成
			files=new File(path);

			FileInputStream file= new FileInputStream(files);

			BufferedReader reader=new BufferedReader(new InputStreamReader(file,"UTF-8"));
			String line;
			String number="";	//msg番号
			String mes="";		//メッセージ本体

			while((line=reader.readLine())!=null){
				if(line.startsWith(";")){			//先頭に;（コメント）があれば無視
				}
				else if(line.startsWith("/")){		//先頭に何も書いていなければ無視
				}
				else if(line.startsWith("\n")){		//先頭に何も書いていなければ無視
				}
				else if(line.startsWith("@")){		//先頭に@があれば無視し配列の番号を次に
					for(int j=1;j<7;j++){			//@の後の３桁「000」の数字を取得
						number+=line.charAt(j);		//ナンバーが入る
					}
				}
				else{
					if(line.endsWith("+")){					//文の最後に＋があれば\nを挿入
						String s=line.replace('+',' ');		//+を表示しない
						mes+=s+"\n";
					}
					else{
						mes+=line;
						message.put(number,mes);
						number="";			//number(mesNO)の初期化
						mes="";				//mes（メッセージ本体）の初期化
					}
				}
			}
			reader.close();
			}
		catch(IOException e){
				System.out.println(e);
		}

	}

}
