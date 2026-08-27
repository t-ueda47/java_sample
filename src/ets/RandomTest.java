package ets;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;	//Randomクラスを使用するためにimport宣言

public class RandomTest {
	public static void main(String[] args) {

		int num;
		//Randomクラスのインスタンス化
		Random randnum =new Random();

		BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));

		try {
			System.out.println("数字を打ち込んで下さい");

			//キーボードからの文字を読み込み、String型lineに代入。
			String line=reader.readLine();

			//キーボードからの文字lineを数値（int型）に変換
			num=Integer.parseInt(line);

			System.out.println("打ち込んだ数字は："+num+"ですね。");

			System.out.println("0から"+(num-1)+"のランダムを発生させます。");

			int ran=randnum.nextInt(num);	//0～num-1までのランダムを発生させる

			System.out.println("発生したランダムの数字は："+ran+"です。");

		} catch (NumberFormatException e) {
			System.out.println("打ち込んだのは数値（int型）ではありません");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
///////////////////////////////////////////////////////////////////////////////////
/*
 * Ramdomクラスを使用するためには以下の手順で行います。
 *
 *
 * ①インポート宣言をする。
 * 		import java.util.Random;
 * ②Ramdomクラスのインスタンスを作成。
 * 		Random randnum =new Random();
 * ③Ramdomクラスのメソッドを使用して乱数を発生。
 * 		int ran=randnum.nextInt(num);
 *
 * nextInt()メソッドは、0から(num-1)の乱数を発生させることができます。
 * もし10から20までの乱数を発生させようとすると以下のように変更します。
 * int ran=randnum.nextInt(10)+10;
 * これによって10～19までの乱数を発生させることが可能です。
 *
 * nexrInt()以外にも
 *
 * nextBoolean()。nextDouble()。nextFloat()。など様々な乱数を発生させる
 * メソッドが用意されています。
 *
 *
 */





