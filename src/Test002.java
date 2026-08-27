public class Test002 {

	public static void main(String[] args) {
		
		boolean doorClose = true;
		
		int count = 0;
		
		//括弧の中が真（true）の時繰り返し処理
		//doorCloseだけでもOK
		while(doorClose == true) {
			System.out.println("ノックする");
			System.out.println("1分待つ");
			
			count = count +1;
			
			if(count > 5) {
				break;
			}
			
		}
	}
	
}