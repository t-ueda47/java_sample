package thread_stady5;

/**
 * ２つのスレッドを作成
 * LinkedBlockingQueueを使用して、目的のスレッド終了時に
 * 次のスレッドの処理が起こるようにする。
 * チェックするスレッドの方では、その要素「OK」が先頭にあれば処理を再開する。
 *
 * @author ueda
 *
 */

public class MainTaskTest {

	static QueControlTask<String> queControl;

	public static void main(String[] args) {

		//QueControlTaskのインスタンス生成
		queControl = new QueControlTask<String>();

		//LinkedBlockingQueueのインスタンスを生成
		queControl.makeLinkedBlickingQueInstance(2);

		//2つのワーカスレッドとそれをチェックするスレッドを作成
		WorkTask subTask1 = new WorkTask(queControl,"NO",1000);
		WorkTask subTask2 = new WorkTask(queControl,"OK",3000);
		CheckTask subTask3 = new CheckTask(queControl,"OK");

		Thread subTask1Tharead =new Thread(subTask1);
		Thread subTask2Tharead =new Thread(subTask2);
		Thread subTask3Tharead =new Thread(subTask3);

		subTask1Tharead.start();
		subTask2Tharead.start();
		subTask3Tharead.start();
	}

}
