package thread_stady10;


/**
*
* キューコントロールタスク
* WaitQueuControlで順番を設定されたスレッド群の終了と
* 新たに設定するスレッド群のキュー設定が開始可能かどうか
* 決定するキューコントロール。
*
* @author ueda
*
*/
public class MainQueuControl{

	/**	唯一のインスタンス	*/
	private static final MainQueuControl  instance = new MainQueuControl ();

	/**	LinkedBlockingQueue<T>をインスタンスに持つクラス	*/
	private QueControl<String> queControl;

	/**	キューに格納する文字列	*/
	public static final String start = "ALL_THREAD_START";

	/**	キューに格納する文字列	*/
	public static final String end = "ALL_THREAD_END";

	/**
	 * コンストラクター
	 * ※Newできないようにprivate
	 */
	private MainQueuControl () {

		//QueControlTaskのインスタンス生成
		queControl = new QueControl<String>();

		//LinkedBlockingQueueのインスタンスを生成
		queControl.makeLinkedBlickingQueInstance();

		//初期化時にThreadControlスレッドを起動可能にするためキューにセット
		queControl.linkedBlockingQueue.offer(start);

	}

	/**
	 * 個数を指定するキューのインスタンス
	 * 未使用
	 * @param ADV_TASK_NUM
	 */
	public void makeBlockingQue(int ADV_TASK_NUM){
		//LinkedBlockingQueueのインスタンスを生成
		queControl.makeLinkedBlickingQueInstance(ADV_TASK_NUM);
	}

	/**
	 * 個数を指定しないキューのインスタンス
	 */
	public void makeBlockingQue(){
		//LinkedBlockingQueueのインスタンスを生成
		queControl.makeLinkedBlickingQueInstance();
	}


	/**
	 * シングルトンクラスのインスタンス取得メソッド
	 * @return
	 */
	public static MainQueuControl getInstance(){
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
