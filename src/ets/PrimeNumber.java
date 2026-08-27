/*
 * 『素数の導き出し方－総当たり法』
 * ２～入力された数値の間の素数を出力します。
 *
 *
 */

package ets;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;	//Randomクラスを使用するためにimport宣言

public class PrimeNumber {
	public static void main(String[] args) {

		int num;
		BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));

		try {
			System.out.println("２以上の数字を打ち込んで下さい");

			//キーボードからの文字を読み込み、String型lineに代入。
			String line=reader.readLine();

			//キーボードからの文字lineを数値（int型）に変換
			num=Integer.parseInt(line);

			int j;
			//２～numまでの素数を導くプログラム
			for(int i=2;i<=num;i++){	//割られる数字（i÷ｊ）のi
				for(j=2;j<=num;j++){	//割る数字（ｉ÷ｊ）のｊ
					if(i%j==0){			//割ることが出来た
						break;			//ループの1つ外へ（Ａへ）
					}
				}
				if(i==j){		//Ａ（割った数値が、元の数値と同じか？）
					System.out.println(i);	//同じなら素数である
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
/* 『総当たり法の説明』
 * 例えば「４」が素数かどうか検査してみます。素数とは１以外で、自分以外に割り切れることの
 * 出来ない数です。まず２で割れるか、どうか考えると、割り切れるので素数ではありません。
 * プログラムで言えば、割り切れるのでbreak文でＡにジャンプ。そして自分自身（４）ではないの
 * でループがさらに続きます。
 *
 * 次に「５」を考えてみます。割る数を内側のfor文で２，３、４、と増やしていっても割れないの
 * でループは続きます。そしてようやく５になった時点で割り切れるので、break文でＡにジャンプ。
 * そしてif文でチェックすると、割れたのが自分自身（５）なので、System.out.println文で
 * 画面に出力します。
 *
 * このように割る数値を２～次々と増やしていきながら調べる方法を『総当たり法』といいます。
 * ただ常に割る数値を２に戻って増やしていくので、効率的ではありません。処理に時間がかかりま
 * すね。特に偶数（２の倍数）は素数でないことは分かっているので、それすらも内側のfor文で検査
 * するのは、少しもったいないですね。
 *
 * 例えば２は素数なので、最初にSystem.out.println("2")と記述しておき
 * 外側のfor文を以下のように奇数だけをチェックするように改造しても、処理は大幅に軽減されます。
 *
 * for(int i=3;i<=num;i+=2){	//割られる数字（i÷ｊ）のi
 *
 * これはiは３から始まり、２ずつ増えていく奇数だけをチェックする形です。
 *
 */










