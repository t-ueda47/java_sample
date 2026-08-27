package ets;

public class MoziInsert {

	public static void main(String[] args) {
		StringBuilder sb=new StringBuilder();
		sb.append("‚±‚ñ‚É‚¿‚ÍBŒ³‹C‚Å‚·B");

		int moziNum=6;

		if(sb.length()>moziNum){

			sb.insert(moziNum,"\n");
		}

		System.out.println(sb);
	}

}