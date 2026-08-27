package thread_stady7;

public class WaitCheck implements Runnable{

	WaitQueuControllTask waitQueuControllTask = WaitQueuControllTask.getInstance();

	public boolean checkWaitStart(){

		String getStr = waitQueuControllTask.getQueControl().linkedBlockingQueue.peek();

		//nullでない
		while (getStr != null && getStr.equals("WaitStart")) {
			getStr = waitQueuControllTask.getQueControl().linkedBlockingQueue.peek();
		}
		return false;
	}


	@Override
	public void run() {

	}

}
