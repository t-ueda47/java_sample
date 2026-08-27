package thread_stady5;

public class CheckTask implements Runnable{

	QueControlTask<String> queControl;

	private String taskName;

	CheckTask(QueControlTask<String> queControl, final String taskName){
		this.queControl = queControl;
		this.taskName = taskName;
	}

	@Override
	public void run() {

		while(true){
			if((queControl.linkedBlockingQueue.peek()) !=null ){
				//キューの先頭を取り出しチェック
				if(queControl.linkedBlockingQueue.poll().equals(taskName)){
					System.out.println("キュー発見:");
					break;
				}
			}
		}

		//スレッド開始時にスレッド名を表示
		System.out.println("CheckTask:Start");

		try {
			Thread.sleep(1000);

		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		//スレッド終了時にスレッド名を表示
		System.out.println("CheckTask:End");
	}
}

