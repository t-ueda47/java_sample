/**
メッセージの中に組み込まれているw1000tといった制御文字を読み込み、
w1000t～zの間の文章を数値のスピードでThread.sleepsする。
start_point(tの位置）,wait_time（1000）,end_point（z）という３つの
パラメータはそれぞれArrayListに収納。
*/
////////////////////////////////////////////////////////////////////
/**＜注意１＞
現在、wt1000などの制御コードは出力の際に削除しています。
message.replaceAll("[wtz0-9]","");などで出力に不要な文字の中に
削除していない文字[aやbなど何でも]を入れてしまえば、
Listの中の番号がずれ、NullPointerExceptinが出てしまいます。
（注意２）msgの最後に+マークを入れたら、同様にNullPointerExceptinが
出てしまいます
*/
////////////////////////////////////////////////////////////////////
package message_put2.data;

import java.util.*;

public class MakeText extends Readline{

	private List<Integer> wPoint;		//制御文字wの位置
	private List<Integer> tPoint;		//制御文字tの位置
	private List<Integer> waitTime;	//制御文字wとtの間の数値（メッセージスピード）
	private List<Integer> endPoint;	//メッセージスピードが終了になる位置


	public MakeText(){

		readText();		//Readlineクラスのテキスト読み込み

	}

//----------------------------------------------------------------------
//制御文字が複数入っている時、すべての位置情報を取得する
	public void reader(String message,int spd){

		wPoint=new ArrayList<Integer>();		//制御文字wの位置
		tPoint=new ArrayList<Integer>();		//制御文字tの位置
		waitTime=new ArrayList<Integer>();		//制御文字wとtの間の数値
		endPoint=new ArrayList<Integer>();		//メッセージスピードが終了になる位置

		int jx=0;				//制御文字チェック用
		String search="";		//制御文字走査用
		String speed="";		//waitタイムを入れる
		boolean flag=true;		//制御文字チェック用（tが見つかった）

		//制御文字が入っているかチェック
		for(int i=0;i<message.length();i++){					//msgの中身チェック
			search=String.valueOf(message.charAt(i));			//現在位置の文字を取得
			//-----------------------------------
			if(search.equals("w")){								//wが入っているか
				wPoint.add(i);									//wの位置を取得

				//tを探しにいく。見つかればループ抜ける。
				for(int j=i+1;j<message.length()&&flag;j++){
					search=String.valueOf(message.charAt(j));
					if(search.equals("t")){			//tが入っているか
						tPoint.add(j);				//tの位置を取得
						jx=j;
						flag=false;					//tを発見
					}
				}

				flag=true;
				for(int j=i+1;j<jx;j++){						//wとtの間に書かれたタイムを取得
					speed+=String.valueOf(message.charAt(j));	//文字の連結
				}
				waitTime.add(Integer.valueOf(speed));		//連結された文字（100など）を数字に変換
				speed="";		//s3の初期化
			}
			if(search.equals("z")){			//zが入っているか
				endPoint.add(i);			//zの位置を取得
			}
		}
		//-----------------------------------
		//t,z,[数字]の数が等しいか否かチェック

		if(wPoint.size()==tPoint.size()&&tPoint.size()==waitTime.size()&&waitTime.size()==endPoint.size()){
		}
		else{
			System.out.println("****次のmsgの制御文字の数が合っていません****");
		}
		msg_output(message,spd);		//メッセージ出力メソッドへ
	}
//------------------------------------------------------------------------------
//制御文字毎にwaitを入れ、文字を出力
	public void msg_output(String message,int spd){

		//制御文字を表示させない
		String s1=message.replaceAll("[wtz0-9]","");

		//制御文字が１つも埋め込まれていなければメッセージは一定のスピード
		if(tPoint.size()==0 && waitTime.size()==0 && endPoint.size()==0){
			for(int j=0;j<s1.length();j++){
				System.out.print(s1.charAt(j));
				try{
					Thread.sleep(spd);		//msgで指定されたスピードに
				}
				catch(InterruptedException e){
				}
			}
			System.out.print("\n");
		}
		//-----------------------------------------------------------------------
		//制御文字が埋め込まれていれば、文字間が指定のスピードになる
		else{
			int count=0;	//制御文字データの添え字
			for(int i=0;i<message.length();i++){
				if(i==wPoint.get(count)){
					if(tPoint.get(count)+1==endPoint.get(count)){	//tとzがくっついていたら
						try{
							Thread.sleep(waitTime.get(count));
						}
						catch(InterruptedException e){
						}
					}
					else{
						//t～zまでの文字を所定のスピードに
						for(int j=tPoint.get(count)+1;j<endPoint.get(count);j++){
							System.out.print(message.charAt(j));	//そのポイントの文字を出力
							try{
								Thread.sleep(waitTime.get(count));
							}
							catch(InterruptedException e){
							}
						}
					}
					//文字の位置をzのポイントまで
					i=endPoint.get(count);
					//count（添え字）がデータのmaxでなければ
					if(count+1<wPoint.size()){
						count++;	//制御文字データを１つ進める
					}
				}
				else{
					System.out.print(message.charAt(i));
					try{
						Thread.sleep(spd);
					}
					catch(InterruptedException e){
					}
				}
			}
			System.out.print("\n");
		}
	}
//------------------------------------------------------------------------------
}




















