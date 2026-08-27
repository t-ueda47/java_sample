package ets;

public class StringTest {
	public static void main(String[] args) {
		String str1=new String("¢ŠE‚ÌƒiƒQƒAƒc");
		String str2=new String("¢ŠE‚ÌƒiƒQƒAƒc");

		if(str1==str2){
			System.out.println("true");
		}else{
			System.out.println("false");
		}

		String str3="¢ŠE‚ÌƒiƒQƒAƒc";
		String str4="¢ŠE‚ÌƒiƒQƒAƒc";

		if(str3==str4){
			System.out.println("true");
		}else{
			System.out.println("false");
		}

	}

}
