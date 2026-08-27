package thread;

//料理人クラス
class Cook implements Runnable{
	CookingRoom room;
	
	public Cook(CookingRoom room){
		this.room=room;
	}

	@Override
	public void run() {
		room.cook();	//調理室の調理メソッドを実行する
	}
}
//--------------------------------------------------------------
//ウェイタークラス
class Waiter implements Runnable{

	CookingRoom room;

	public Waiter(CookingRoom room){
		this.room=room;		
	}
	
	@Override
	public void run() {
		room.spread();	//調理室の配膳メソッドを実行する		
	}
}

//--------------------------------------------------------------
public class Exec {

	public static void main(String[] args) {
		CookingRoom room=new CookingRoom();
		Thread t1=new Thread(new Cook(room));
		Thread t2=new Thread(new Cook(room));
		Thread t3=new Thread(new Cook(room));
		
		Thread t4=new Thread(new Waiter(room));
		Thread t5=new Thread(new Waiter(room));
		Thread t6=new Thread(new Waiter(room));
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t5.start();
		t6.start();
	}
}
