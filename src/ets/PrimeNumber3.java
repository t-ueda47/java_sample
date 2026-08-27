/*
 * 『素数の導き出し方－エラストテネスの篩を使った方法』
 * ３～入力された数値の間の素数を出力します。
 *
 *
 */

package ets;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Random;	//Randomクラスを使用するためにimport宣言

public class PrimeNumber3 {
	public static void main(String[] args) {

		boolean debug=false;

		ArrayList<Integer> num=new ArrayList<Integer>();

		num.add(2);

		BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));

		try {
			System.out.println("３以上の数字を打ち込んで下さい");

			//キーボードからの文字を読み込み、String型lineに代入。
			String line=reader.readLine();

			//キーボードからの文字lineを数値（int型）に変換
			int numSet=Integer.parseInt(line);

			boolean flg=false;

			int i;
			//３～numまでの素数を導くプログラム
			for(int n=3;n<=numSet;n+=2){				//３～入力数ループ（その中でも奇数のみ）。
				for(i=0;i<num.size();i++){				//０から「セットされた箱（List）」分だけループ
					if(n%num.get(i)==0){				//セットされた箱（List）の中の数値で割り切れた
						flg=false;
						break;						//ループの1つ外へ（Ａへ）
					}else{
						flg=true;

						//デバッグ用
						if(debug)System.out.println("i="+i+":in");	//
						if(debug)System.out.println("n="+n+":in");	//
					}
				}
				//Ａ
				if(flg){
					num.add(n);
					flg=true;

					//デバッグ用
					if(debug)System.out.println("素数セット");	//
					if(debug)System.out.println("i="+i+":in");	//
					if(debug)System.out.println("n="+n+":in");	//
					if(debug)System.out.println("－－－－－－－－－");	//
				}

			}
			for(int n=0;n<num.size();n++){			//０から「セットされた箱（List）」分だけループ
					System.out.println(num.get(n));	//箱に入れられた数値（素数）を表示
			}


		} catch (NumberFormatException e) {
			System.out.println("打ち込んだのは数値（int型）ではありません");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
///////////////////////////////////////////////////////////////////////////////////
/* 『総当たり法の説明』
 *
 *
 */










