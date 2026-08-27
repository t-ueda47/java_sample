package ets;

import java.io.*;

public class ProgramSample2 {
	public static void main(String[] args) {
		BufferedReader user_input = new BufferedReader(new InputStreamReader(System.in));

		int[] array ;			//入力された数値
		int[] multi;			//入力された数値*（1～9）の数値が入る
		array = new int[5];		//入力された数値を５回受付
		multi = new int[10];	//multi[1]～multi[9]までには、入力された数値＊（1～9）の数値が入る
								//multi[0]は未使用

		try{
			for(int i = 0; i < 5; i++){
				System.out.println("1～9までの整数を1つ入力してください");
				String line = user_input.readLine();
				array[i] = Integer.parseInt(line);
			}


			System.out.println("それぞれの九九の段を表示します");

			for(int i = 0; i < array.length; i++){
				System.out.println(array[i] + "の段" + ": ");

				for(int j = 1; j < multi.length; j++){

					multi[j] = kuku(array[i], j);
					System.out.print(multi[j] + ", ");
				}
				System.out.println("");
			}

		} catch(IOException e) {
			System.out.println(e);
		} catch(NumberFormatException e){
			System.out.println("入力が正しくありません");
		}

	}

	public static int kuku(int n, int m){

			return (n * m);

	}
}