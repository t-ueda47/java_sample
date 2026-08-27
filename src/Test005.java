import java.util.Random;

public class Test005 {

	public static void main(String[] args) {
		
		System.out.println("あなたの運勢を占います");
		
		//1～5の乱数を発生
		int fortune = new Random().nextInt(5)+1;
		
		switch(fortune) {
		
			case 1,2 -> {
				System.out.println("いいね");
			}
			case 3 ->{
				System.out.println("ふつう");
			}
			
			case 4 ->{
				System.out.println("う～ん");			
			}
			default->{
				System.out.println("わるい");							
			}
		}
		
	}
		
}
