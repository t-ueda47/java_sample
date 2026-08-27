package thread;

public class CookingRoom {
	boolean flag;	//料理があるときture、ないときfalse
	int dish=0;		//何番目の料理かを示す値

//-------------------------------------------------------------
//料理人用
	synchronized void cook(){
		while(flag){	//料理があれば
			try {
				wait();	//通知されるまで待合室で待つ
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		dish++;			//１増やして料理を作ったことを表す
		flag=true;		//料理があると記録
		notifyAll();	//待合室の全員に通知する
	}
//-------------------------------------------------------------
//ウェイタ－用
	synchronized void spread(){
		while(!flag){	//料理がなければ
			try {
				wait();	//通知されるまで待合室で待つ
			} catch (InterruptedException e) {
				e.printStackTrace();
			}			
		}
		System.out.println(dish+"番目の料理");
		flag=false;
		notifyAll();	//待合室の全員に通知する		
	}
}
