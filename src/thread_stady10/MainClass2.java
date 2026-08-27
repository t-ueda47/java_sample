package thread_stady10;



/**
 *
 * mainクラス内に匿名クラスでスレッドを作成しているが、
 * これはAndroidへの移植を念頭に置いてのものです（メインスレッドでループは使えない）。
 * @author ueda
 *
 */
public class MainClass2 {

	/**	キューのセットと各スレッド起動をコントロールするキュー	*/
	private static MainQueuControl startQueuControllTask = MainQueuControl .getInstance();

	public static void main(String[] args) {

		new Thread(new Runnable(){

			@Override
			public void run() {

				//動かすスレッドを文字列Listにする（ThreadMethodクラス起動時にキューにセット）
				MainControlThread.threadQueuTermSet("FadeInChara2",false);
				MainControlThread.threadQueuTermSet("FadeInChara1",true);
				MainControlThread.threadQueuTermSet("WaitTask",false);
				MainControlThread.threadQueuTermSet("FadeOutChara2",false);
				MainControlThread.threadQueuTermSet("FadeOutChara1",true);

				//上で登録された各スレッドを動かす
				ThreadMethod.mainThreadStart();

				//------------------------------------------------------------------------------
				//上の処理が終わってるかどうかチェック
				checkTaskEnd();

				//動かすスレッドを文字列Listにする（ThreadMethodクラス起動時にキューにセット）
				MainControlThread.threadQueuTermSet("FadeInChara1",false);
				MainControlThread.threadQueuTermSet("FadeOutChara1",false);

				//上で登録された各スレッドを動かす
				ThreadMethod.mainThreadStart();

				//------------------------------------------------------------------------------

			}

		}).start();
	}

	/**
	 * 各種スレッドが終了しているかキューの中身を見てチェック
	 * 終わっていれば次の処理を許可するキューを入れる。
	 */
	private static void checkTaskEnd(){
		// startQueuControlのスレッドが終わるまでループ
		while (!startQueuControllTask.getQueControl().linkedBlockingQueue.peek().equals(MainQueuControl.end)) {}

		try {
			//キューを取り出す（end文字列）
			startQueuControllTask.getQueControl().linkedBlockingQueue.take();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		//キューのセット（start文字列）
		startQueuControllTask.getQueControl().linkedBlockingQueue.offer(MainQueuControl.start);

		System.out.println(startQueuControllTask.getQueControl().linkedBlockingQueue.toString());
	}

}
