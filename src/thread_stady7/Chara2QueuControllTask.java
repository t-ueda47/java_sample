package thread_stady7;


/**
*
* キューコントロールタスク
* @author ueda
*
*/
public class Chara2QueuControllTask{

	/**	唯一のインスタンス	*/
	private static final Chara2QueuControllTask  instance = new Chara2QueuControllTask ();

	/**	LinkedBlockingQueue<T>をインスタンスに持つクラス	*/
	private QueControl<String> queControl;

	/**	タスク数	*/
	private final int ADV_TASK_NUM = 4;


	/**
	 * コンストラクター
	 * ※Newできないようにprivate
	 */
	private Chara2QueuControllTask () {

		//QueControlTaskのインスタンス生成
		queControl = new QueControl<String>();

		//LinkedBlockingQueueのインスタンスを生成
		queControl.makeLinkedBlickingQueInstance(ADV_TASK_NUM);

	}

	/**
	 * シングルトンクラスのインスタンス取得メソッド
	 * @return
	 */
	public static Chara2QueuControllTask getInstance(){
		return instance;
	}


	/**
	 * QueControlTaskのゲッターメソッド
	 * @return
	 */
	public QueControl<String> getQueControl() {
		return queControl;
	}

	/**
	 * QueuにFadeInの要素を入れる
	 */
	public void fadeInQueuSet(String Msg){
		queControl.linkedBlockingQueue.offer(Msg);
	}

	/**
	 * QueuにFadeOutの要素を入れる
	 */
	public void fadeOutQueuSet(String Msg){
		queControl.linkedBlockingQueue.offer(Msg);
	}

}
