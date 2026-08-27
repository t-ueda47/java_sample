package design_pattern;

/**
 * before()→execute()→after()という順番でメソッドを呼び出したいとします。
 * でもこの方法だと、execute()の中で例外を投げられたときに、after()が実行されません。
 * そんなときに使用するのがBefore/After(ビフォー・アフター)パターンです
 *
 */

public class BeforeAfterPattern {

	static public abstract class Executor {

	    protected abstract void before();
	    protected abstract void execute(int a);
	    protected abstract void after();

	    public void perform(int a) {
	        before();
	        try {
	            execute(a);
	        } finally {
	            after();
	        }
	    }
	}

	static class Practice extends Executor{

		@Override
		protected void before() {
	    	System.out.println("ファイルのオープン");
		}

		@Override
		protected void execute(int a) {
			try{
				int ans = 8/a;
				System.out.println(ans);
			}catch(Exception e){
				System.out.println("エラー");
			}
		}

		@Override
		protected void after() {
	    	System.out.println("ファイルのクローズ");
		}

	}

	public static void main(String[] args) {
		Practice practice = new Practice();
		practice.perform(0);
	}

}
