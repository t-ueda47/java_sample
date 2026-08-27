package thread_stady10;


/**
*
* キューコントロールタスク
* フェードイン/アウト等のスレッド処理の間に使用する
* スレッドの順番を扱うキュー
*
* @author ueda
*
*/
public class ThreadQueuControl{

	/**	唯一のインスタンス	*/
	private static final ThreadQueuControl  instance = new ThreadQueuControl ();

	/**	LinkedBlockingQueue<T>をインスタンスに持つクラス	*/
	private QueControl<String> queControl;


	/**
	 * コンストラクター
	 * ※Newできないようにprivate
	 */
	private ThreadQueuControl () {

		//QueControlTaskのインスタンス生成
		queControl = new QueControl<String>();

	}

	/**
	 * ブロッキングキューのインスタンス化
	 * 個数を指定
	 * @param ADV_TASK_NUM
	 */
	public void makeBlockingQue(int ADV_TASK_NUM){
		//LinkedBlockingQueueのインスタンスを生成
		queControl.makeLinkedBlickingQueInstance(ADV_TASK_NUM);
	}

	/**
	 * ブロッキングキューのインスタンス化
	 */
	public void makeBlockingQue(){
		//LinkedBlockingQueueのインスタンスを生成
		queControl.makeLinkedBlickingQueInstance();
	}

	/**
	 * シングルトンクラスのインスタンス取得メソッド
	 * @return
	 */
	public static ThreadQueuControl getInstance(){
		return instance;
	}


	/**
	 * QueControlTaskのゲッターメソッド
	 * @return
	 */
	public QueControl<String> getQueControl() {
		return queControl;
	}


}
