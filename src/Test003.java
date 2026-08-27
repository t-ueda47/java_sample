import java.util.Scanner;

public class Test003 {

	public static void main(String[] args) {
		
		//定数宣言
		final int MAX_NUMBER = 100;
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("好きな数字を入力してください");
		
		//整数の入力
		int number = scanner.nextInt();
		
		
		if(MAX_NUMBER < number) {
			System.out.println("100より大きい");
		}else {
			System.out.println("100より小さい");
		}
		
		
		System.out.println("名前を入力してください");
		
		String str = scanner.next();
		
		System.out.println(str+"さんはじめまして");
		
		System.out.println("円周率を小数点2桁まで入力してください");
		
		double ax = scanner.nextDouble();
		
		if(ax == 3.14) {
			System.out.println("正解");
		}else {
			System.out.println("間違いです。3.14です");
		}
		
	}

}
