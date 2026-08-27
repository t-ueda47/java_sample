package ets;

import java.io.*;

public class ProgramSample3 {
	public static void main(String[] args) {
		BufferedReader user_input = new BufferedReader(new InputStreamReader(System.in));

		int[] array ;			//入力された数値
		int[] multi;			//入力された数値*（1～9）の答が入る
		array = new int[5];		//入力された数値を５回受付
		multi = new int[9];		//multi[0]～multi[8]までには、答が入る

		try{
			for(int i = 0; i < array.length; i++){
				System.out.println("1～9までの整数を1つ入力してください");
				String line = user_input.readLine();
				array[i] = Integer.parseInt(line);
			}


			System.out.println("それぞれの九九の段を表示します");

			for(int i = 0; i < array.length; i++){
				System.out.println(array[i] + "の段" + ": ");
				int number=1;	//入力された数値にかける１～９の数値

				/**ここは答を収納する配列multiの分だけループさせるので
				 * multi[0]から始める必要があります。
				 */
				for(int j = 0; j < multi.length; j++){
					multi[j] = kuku(array[i], number);
					System.out.print(multi[j] + ", ");
					number++;	//かける数値を+1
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