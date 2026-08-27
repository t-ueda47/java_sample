package thread_stady7;


/**
*
* キューコントロールタスク
* @author ueda
*
*/
public class WaitQueuControllTask{

	/**	唯一のインスタンス	*/
	private static final WaitQueuControllTask  instance = new WaitQueuControllTask ();

	/**	LinkedBlockingQueue<T>をインスタンスに持つクラス	*/
	private QueControl<String> queControl;

	/**	タスク数	*/
	private final int ADV_TASK_NUM = 4;


	/**
	 * コンストラクター
	 * ※Newできないようにprivate
	 */
	private WaitQueuControllTask () {

		//QueControlTaskのインスタンス生成
		queControl = new QueControl<String>();

		//LinkedBlockingQueueのインスタンスを生成
		queControl.makeLinkedBlickingQueInstance(ADV_TASK_NUM);


	}

	/**
	 * シングルトンクラスのインスタンス取得メソッド
	 * @return
	 */
	public static WaitQueuControllTask getInstance(){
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
