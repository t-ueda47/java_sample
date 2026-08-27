package design_pattern;

/**
 * Hook Operation(フック・オペレーション)パターン。
 * このパターンは、メソッドの実際の処理の前後に「フック」をつけておき、
 * 前処理・後処理を別のクラスに行わせるものです。 バリエーションとしては、
 * 前処理・後処理の片方だけでもかまいません。
 *
 */
public class HookOperationPattern {

	static abstract class Hook{
		public abstract void preHook();
		public abstract void postHook();
	}

	/**
	 * NullHookクラスは、Buttonクラスと共にNull Objectパターンを構成しています。
	 * 何もしないpreHook, postHookメソッドを用意することで、
	 * Buttonクラスのhookフィールドが「nullだったら」「nullでなかったら」という
	 * 条件判断が不要になります。
	 *
	 *
	 */
	static class NullHook extends Hook{
		@Override
		public void preHook() {
		}

		@Override
		public void postHook() {
		}
	}

	static class LogHook extends Hook{

		@Override
		public void preHook() {
			System.out.println("LogHook:preHook");
		}

		@Override
		public void postHook() {
			System.out.println("LogHook:postHook");
		}
	}

	/**
	 * 実質的な実行クラス
	 * ３つのクリック処理を持つdoClick()メソッドを持つ
	 *
	 */
	static class Button{
		private String name;
		private Hook hook;

		public Button(String name, Hook hook) {
			this.name = name;
			this.hook = hook;
		}

		/**
		 * nameしか受け取らないコンストラクタ。
		 * 自動的に第二引数に参照型を受け取る同クラス内の
		 * コンストラクタにデータを渡している
		 * @param name
		 */
		public Button(String name){
			/**
			 * 同じクラスのコンストラクタを読み出し
			 */
			this(name,new NullHook());
		}

		/**
		 * ３つのクリック処理を走らせるメソッド
		 * メソッドの並びが重要であることから、
		 * ここではオーバロード不可のfinalで修飾している。
		 */
		public final void doClick(){
			hook.preHook();
			click();
			hook.postHook();
		}
		protected void click(){
			System.out.println(name+":click");
		}
	}

	/**
	 * メインメソッド
	 * @param args
	 */
	public static void main(String[] args) {
		Button button1 = new Button("button1");
		button1.doClick();

		Button button2 = new Button("button2",new LogHook());
		button2.doClick();

	}

}
