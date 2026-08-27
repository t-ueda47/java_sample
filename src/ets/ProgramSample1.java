package ets;

import java.io.*;

public class ProgramSample1 {
	public static void main(String[] args) {
		BufferedReader user_input = new BufferedReader(new InputStreamReader(System.in));

		int[] array ;
		int[] multi;
		array = new int[5];
		multi = new int[10];

		try{
			for(int i = 0; i < 5; i++){
				System.out.println("1`9‚Ü‚Å‚Ì®”‚ð1‚Â“ü—Í‚µ‚Ä‚­‚¾‚³‚¢");
				String line = user_input.readLine();
				array[i] = Integer.parseInt(line);
			}


			System.out.println("‚»‚ê‚¼‚ê‚Ì‹ã‹ã‚Ì’i‚ð•\Ž¦‚µ‚Ü‚·");

			for(int i = 0; i < array.length; i++){
				System.out.println(array[i] + "‚Ì’i" + ": ");
				for(int j = 1; j < 10; j++){
					multi[j] = kuku(array[i], j);
					System.out.print("multi["+j+"]"+multi[j] + ", ");
				}
				System.out.println("");
			}


		} catch(IOException e) {
			System.out.println(e);
		} catch(NumberFormatException e){
			System.out.println("“ü—Í‚ª³‚µ‚­‚ ‚è‚Ü‚¹‚ñ");
		}

	}

	public static int kuku(int n, int m){

			return (n * m);

	}
}