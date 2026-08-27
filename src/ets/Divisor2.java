/*
 * 『２つの数字の公約数及び最大公約数の求め方』
 *  －ユークリッド互除法－
 *
 */

package ets;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;	//Randomクラスを使用するためにimport宣言

public class Divisor2 {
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

			//大きい方の数値を代入
			int maxNum=Math.max(numA, numB);

			//小さい方の数値を代入
			int minNum=Math.min(numA, numB);

			//メソッドを呼び出して、その結果をmaxDivisorに代入
			int maxDivisor=checkDivisor(maxNum,minNum);

			System.out.println("数値"+numA+"と"+numB+"の最大公約数は"+maxDivisor);


		} catch (NumberFormatException e) {
			System.out.println("打ち込んだのは数値（int型）ではありません");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
//-------------------------------------------------
//最大公約数を求めるメソッド（再帰処理）
	public static int checkDivisor(int x,int y){
		if(y==0){
			return x;
		}else{
			return checkDivisor(y,x%y);
		}

	}
}
///////////////////////////////////////////////////////////////////////////////////
/* ユークリッド互除法も再帰処理も概念が難しいので、
 * 別紙を参照してください。
 *
 *
 *
 *
 */










