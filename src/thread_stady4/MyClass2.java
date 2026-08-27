package thread_stady4;

public class MyClass2 implements Runnable{

    private MyClassCallbacks2 myClassCallbacks2;

	public interface MyClassCallbacks2 {
        public void callbackMethod();
    }

    public void setCallbacks2(MyClassCallbacks2 myClassCallbacks2){
        this.myClassCallbacks2 = myClassCallbacks2;
    }

	@Override
	public void run() {

		//スレッド開始時にスレッド名を表示
		System.out.println("Main:Start");
			try {
				for(int i=0;i<5;i++){

					Thread.sleep(1000);
//					System.out.println(getName()+":"+i);
					System.out.println(i);
				}
		        myClassCallbacks2.callbackMethod();

			} catch (InterruptedException e) {
				e.printStackTrace();
			}
	}

}
