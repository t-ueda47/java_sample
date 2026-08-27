
public class VarUsageSample {

	public static void main(String[] args) {
		
		/**
		 * パターン1: 従来通りの書き方（型を明示する）
		 */
		String name1 = "太郎";
        int age1 = 25;
        double price1 = 1280.5;
        boolean isReady1 = true;
		
        if (isReady1) {
        	System.out.println(name1 + "さん（" + age1 + "歳）の");
            System.out.println("お会計は税込みで " + price1 + " 円です。");
        }
        
        System.out.println(); // 改行用
        
        /**
		 * パターン2: varを使った書き方（型推論）
		 */
		String name2 = "花子";
        int age2 = 30;
        double price2 = 900.5;
        boolean isReady2 = true;
        
        if (isReady2) {
        	System.out.println(name2 + "さん（" + age2 + "歳）の");
            System.out.println("お会計は税込みで " + price2 + " 円です。");
        }
        

	}

}
