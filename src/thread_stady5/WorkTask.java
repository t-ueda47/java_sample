package thread_stady5;


public class WorkTask implements Runnable{

	QueControlTask<String> queControl;

	private String taskName;

	private int waitTime;

	/**
	 * コンストラクター
	 * @param queControl
	 */
	WorkTask(QueControlTask<String> queControl, final String taskName, final int waitTime){
		this.queControl = queControl;
		this.taskName = taskName;
		this.waitTime = waitTime;
	}

	@Override
	public void run() {

		//スレッド開始時にスレッド名を表示
		System.out.println("WorkTask-" + taskName + "Start");
		try {

			Thread.sleep(waitTime);

			//スレッド終了時にスレッド名を表示
			System.out.println("WorkTask-" + taskName + "End");

			//キューの末尾に要素を入れる
			queControl.linkedBlockingQueue.put(taskName);

		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}
}

