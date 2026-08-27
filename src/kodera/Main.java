package kodera;

import javax.swing.JFrame;

public class Main implements Callbacks{

	static ReturnAction retAct;
	static ReturnAction2 retAct2;

	//Callbackのインスタンスを返すためのコンストラクター
	Main(){
		// ユーザ選択結果取得クラス呼出
		retAct = new ReturnAction(this);
		retAct.setSize(300, 300);
		retAct.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		retAct.setLocationRelativeTo(null);
		retAct.setVisible(true);
	}

	public static void main(String[] args) {

		//コンストラクターを走らせ、Callbacksのインスタンスをフィールドに設置
		new Main();

	}

	/**
	 * フレームテスト1のコールバック処理
	 */
	@Override
	public void callbackReturnAction(String retVal1) {

		System.out.println("getValueメソッドで取得した選択肢：" + retVal1);

		//フレームテスト１を閉じる
		//retAct.dispose();


		// フレームテスト２が発生していない場合のみユーザ選択結果取得クラス呼出
		if(retAct2 == null || !retAct2.isDisplayable()) {
			retAct2 = new ReturnAction2(this);
			retAct2.setSize(300, 300);
			retAct2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			retAct2.setLocationRelativeTo(null);
			retAct2.setVisible(true);
		}

	}

	/**
	 * フレームテスト2のコールバック処理
	 */
	@Override
	public void callbackReturnAction2(String retVal1) {

		System.out.println("getValueメソッドで取得した選択肢2：" + retVal1);

		//フレームテスト２を閉じる
		//retAct2.dispose();

	}






}
