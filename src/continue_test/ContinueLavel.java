package continue_test;

public class ContinueLavel {

	public static void main(String[] args) {
		myloop:
		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 10; j++) {
				if (j % 2 == 0) {
					System.out.println("i="+i+":j="+j+":"+j%2);
					continue myloop;
				}
				System.out.println("A");
			}
		}
		System.out.println("Loop End");
	}

}
