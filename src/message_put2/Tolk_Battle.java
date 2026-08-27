package message_put2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import message_put2.data.MakeText;

//-----------------------------------------------
public class Tolk_Battle{

	static MakeText makeText=new MakeText();
	static int N=100;

	static String msg001=makeText.message.get("msg001");
	static String msg002=makeText.message.get("msg002");
	static String msg003=makeText.message.get("msg003");
	static String msg004=makeText.message.get("msg004");
	static String msg005=makeText.message.get("msg005");
	static String msg006=makeText.message.get("msg006");
	static String msg007=makeText.message.get("msg007");
	static String msg008=makeText.message.get("msg008");
	static String msg009=makeText.message.get("msg009");
	static String msg010=makeText.message.get("msg010");
	static String msg011=makeText.message.get("msg011");
	static String msg012=makeText.message.get("msg012");
	static String msg013=makeText.message.get("msg013");
	static String msg014=makeText.message.get("msg014");
	static String msg015=makeText.message.get("msg015");
	static String msg016=makeText.message.get("msg016");
	static String msg017=makeText.message.get("msg017");
	static String msg018=makeText.message.get("msg018");

//------------------------------------------------------------------------------------
	public static void main(String[] args) {
	
	boolean Flag=true;

		while(Flag){
			System.out.println("チェックするシーンを選択してください");
			System.out.println("１：古代エルフの都の終焉");	//
			System.out.println("２：冒険者シムゾンの狂乱");	//

			BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));

				try{
					String line=reader.readLine();
					int push_no=Integer.parseInt(line);

					switch(push_no){
						case 1:
								tolk_event();
								Flag=false;
								break;
						case 2:
								tolk_event2();
								Flag=false;
								break;
						default:
								System.out.print((push_no)+"番のシーンは登録されていません");
								break;
					}
				}
				catch(IOException e){
					System.out.println(e);
				}
				catch(NumberFormatException e){
					System.out.println("入力が正しくありません。");
				}
		}
	}
//----------------------------------------------------------------------
	public static void tolk_event(){

		makeText.reader(msg001,N);
		key_push();
		makeText.reader(msg002,N);
		key_push();
		makeText.reader(msg003,N);
		key_push();
		makeText.reader(msg004,N);

	}
//----------------------------------------------------------------------
	public static void tolk_event2(){

		makeText.reader(msg010,N);
		key_push();
		makeText.reader(msg011,N);
		key_push();
		makeText.reader(msg012,N);
		key_push();
		makeText.reader(msg013,N);

	}
//-----------------------------------------------------------------------
//キー待ちコマンド
	public static void key_push(){

		BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
		try{
			reader.readLine();
		}
		catch(IOException e){
			System.out.println(e);
		}

	}
//-----------------------------------------------------------------------
}


