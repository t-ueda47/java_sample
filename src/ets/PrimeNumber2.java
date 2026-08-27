/*
 * 『素数の導き出し方－エラストテネスの篩を使った方法１』
 * ３～入力された数値の間の素数を出力します。
 *
 *
 */

package ets;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;	//Randomクラスを使用するためにimport宣言

public class PrimeNumber2 {
	public static void main(String[] args) {

		boolean prime[];	//true or false の箱を準備
		int num;
		BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));

		try {
			System.out.println("３以上の数字を打ち込んで下さい");

			//キーボードからの文字を読み込み、String型lineに代入。
			String line=reader.readLine();

			//キーボードからの文字lineを数値（int型）に変換
			num=Integer.parseInt(line);

			//true or falseの箱を入力数分用意
			prime=new boolean[num];		//prime[0]～prime[num]

			//すべての箱（数字）を最初はtrue（素数）と仮定する
			for(int n=0;n<num;n++){
				prime[n]=true;
			}

			//配列の添え字を数字と見なしているので、0と1は除く
			for(int i=2;i<num;i++){
				//まず２は素数なので表示。
				if(prime[i]){
					System.out.println(i);
				}
				//素数の倍数は素数でない
				for(int j=i*i;j<num;j+=i){
					prime[j]=false;
				}
			}

		} catch (NumberFormatException e) {
			System.out.println("打ち込んだのは数値（int型）ではありません");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
///////////////////////////////////////////////////////////////////////////////////










