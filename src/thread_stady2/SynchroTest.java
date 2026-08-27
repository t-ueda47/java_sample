package thread_stady2;

public class SynchroTest extends Thread{

	private static int a[] ={10,10};

	int n;

	SynchroTest(int n){
		this.n=n;
	}

	public static void main(String[] args) {
		SynchroTest t1 = new SynchroTest(0);
		SynchroTest t2 = new SynchroTest(1);
		t1.start();
		t2.start();
	}

	@Override
	public void run() {
		SynchroTest.setValue(n, n);
	}

	protected static synchronized void setValue(int index, int value) {
		a[index] = value;
		System.out.println(a[0] + "," + a[1]);
	}

}

/**
 * 最初にt1のrunが走った場合→setValueメソッドで「setValue(0,0)」となり
 * a[0] = 0;	a[1]=10
 * 次にt2のrunが走り、setValue(1,1)となり
 * a[1] = 1;	a[0]=0
 *
 * 表示は
 * 0,10
 * 0,1
 *
 * 最初にt2のrunが走った場合、setValue(1,1)となり
 * a[1] = 1;	a[0]=10
 * 次にt1のrunが走り、setValue(0,0)となり
 * a[0] = 0;	a[1]=1
 *
 * 表示は
 * 10,1
 * 0,1
 *
 */


