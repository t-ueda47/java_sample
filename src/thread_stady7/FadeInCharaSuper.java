package thread_stady7;

import java.util.concurrent.CountDownLatch;

public class FadeInCharaSuper extends WaitCheck implements Runnable{

	String msg;
	CountDownLatch mLatch;

	public FadeInCharaSuper(String msg, CountDownLatch mLatch) {
		this.msg = msg;
		this.mLatch = mLatch;
	}

	@Override
	public void run() {

	}

}
