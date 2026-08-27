/*
 * 『２つの数字の公約数及び最大公約数の求め方』
 *
 */

package ets;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;	//Randomクラスを使用するためにimport宣言

public class Divisor {
	public static void main(String[] args) {

		int numA,numB;
		BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));

		try {

			System.out.println("数値Ａを入力してください");

			//キーボードからの文字を読み込み、String型lineに代入。
			String line=reader.readLine();
			//キーボードからの文字lineを数値（int型）に変換
			numA=Integer.parseInt(line);

			System.out.println("数値Ｂを入力してください");

			//キーボードからの文字を読み込み、String型lineに代入。
			line=reader.readLine();
			//キーボードからの文字lineを数値（int型）に変換
			numB=Integer.parseInt(line);

			//最大公約数の初期化
			int maxDivisor=0;

			System.out.println("数値"+numA+"と"+numB+"の公約数は");

			//numAとnumB、小さい方の数字を選ぶ
			int checkNum=Math.min(numA, numB);

			//約数は０は含まないので１から小さい方の数字までループ
			for(int i=1;i<=checkNum;i++){
				if(numA%i==0 && numB%i==0){		//どちらの数字でも割り切れれば公約数
					System.out.print(i+" ");	//公約数の出力
					maxDivisor=i;	//一番最後のどっちでも割り切れた数値＝最大公約数
				}
			}

			System.out.println("");
			System.out.println("数値"+numA+"と"+numB+"の最大公約数は"+maxDivisor);
			System.out.println(maxDivisor);


		} catch (NumberFormatException e) {
			System.out.println("打ち込んだのは数値（int型）ではありません");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
///////////////////////////////////////////////////////////////////////////////////
/* 『公約数、最大公約数の求めかた』
 * ①まず公約数とは、二つの数値のうち、どちらも割り切れる数値を意味するので、
 * 小さい方の数値を選択します。
 *
 * ②二つの数値がどちらも割り切れる数値を１から初めて、小さい方の数値まで
 * 順々に調べていきます。これがfor文の中のif文のチェックです。
 *
 * ③調べていった結果、一番最後にHITした数値が、すなわち最大公約数です。
 *
 */










