package thread_stady4;

public class MyClass extends Thread{

    private MyClassCallbacks myClassCallbacks;

	public interface MyClassCallbacks {
        public void callbackMethod();
    }

    public void setCallbacks(MyClassCallbacks myClassCallbacks){
        this.myClassCallbacks = myClassCallbacks;
    }

	@Override
	public void run() {

		//スレッド開始時にスレッド名を表示
		System.out.println("Main:Start");
			try {
				for(int i=0;i<5;i++){

					Thread.sleep(1000);
					System.out.println(getName()+":"+i);
				}
		        myClassCallbacks.callbackMethod();

			} catch (InterruptedException e) {
				e.printStackTrace();
			}
	}

}
