package thread_stady10;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/**
 *
 * 各スレッドをキューの順番に始動させる。
 * @author ueda
 *
 */
public class MainControlThread implements Runnable{

	/**	各スレッドの行動順番を格納したキュー	*/
	private ThreadQueuControl threadQueuControl = ThreadQueuControl.getInstance();

	/**	キューのセットと各スレッド起動をコントロールするキュー	*/
	private MainQueuControl mainQueuControl = MainQueuControl .getInstance();

	/**	各スレッドを一意のものにするための「_」以下の数字	*/
	private static int number;

	/**	行動順番のキュー内の文字列格納用	*/
	private String[] inQueuList;

	/**	行動順番を指定してきた時にセットする文字列List	*/
	private static Map<String,Boolean> setQueuList = Collections.synchronizedMap(new LinkedHashMap<String,Boolean>());

	/**	スレッドの待ち合わせ	*/
	private CountDownLatch countDownLatch;

	/**
	 * キューに入れる文字列Listの準備
	 * @param queuName(キューの名前)
	 * @param noWait（このスレッドを待つか否か）
	 */
	public static void threadQueuTermSet(String queuName,boolean noWait){

		//List上の文字列の作成（その際一意の文字にするため数字を後ろにつける）
		queuName = queuName+"_"+number;

		//数値が100以上になれば初期化
		if(number < 100){
			number++;
		}else{
			number=0;
		}

		//キューに格納するための文字列Listにセットする
		setQueuList.put(queuName,noWait);

	}

	@Override
	public void run() {

		// Queuの先頭に該当要素(start)がある間ループ
		while (!mainQueuControl.getQueControl().linkedBlockingQueue.peek().equals(MainQueuControl.start)) {}

		System.out.println(getClass().getName() + ":スタート");

		//スレッド名を格納したListのチェック
		if(setQueuList.size()==0){
			System.err.println("起動させるスレッドの文字列がセットされていません");
			return;
		}

		//登録された文字列の数ぶんキューの容量を確保
		threadQueuControl.makeBlockingQue(setQueuList.size());

		//待ち合わせをするスレッド数を指定
		countDownLatch = new CountDownLatch(setQueuList.size());

		//List上の文字列をキューに格納
		for(String queuName : setQueuList.keySet()){
			//waitQueuControllTask.getQueControl().linkedBlockingQueue.offer(queuName+"_"+number);
			//number++;
			threadQueuControl.getQueControl().linkedBlockingQueue.offer(queuName);
		}

		//キューに格納するための文字列+行動を入れたArrayリストの初期化
		setQueuList.clear();

		//Threadキューの中の文字列を取得
		inQueuList = threadQueuControl.getQueControl().linkedBlockingQueue.toArray(new String[0]);

		System.out.println("ThreadControl："+threadQueuControl.getQueControl().linkedBlockingQueue.toString());

		//Threadキューの中が空
		if(inQueuList == null){
			System.err.println("キューになにも入っていません");
			return;
		}

		//Threadキューの中の文字列を見ていく
		for(String name:inQueuList){

			//Threadキューの中に格納された文字列から「_」のindex取得
			int indexNum = name.lastIndexOf("_");

			//「_」以下の文字を無視
			String queuName = name.substring(0, indexNum);

			boolean noWait = false;
			if(setQueuList.get(name)!= null){
				noWait = setQueuList.get(name);
			}

			//Threadキューの文字列に従って指定のスレッド起動
			if(queuName.equals("FadeInChara1")){

				ThreadMethod.fadeInChara1(name,noWait,countDownLatch);

			}else if(queuName.equals("FadeInChara2")){

				ThreadMethod.fadeInChara2(name,noWait,countDownLatch);

			}else if(queuName.equals("FadeOutChara1")){

				ThreadMethod.fadeOutChara1(name,noWait,countDownLatch);

			}else if(queuName.equals("FadeOutChara2")){

				ThreadMethod.fadeOutChara2(name,noWait,countDownLatch);

			}else if(queuName.equals("WaitTask")){

				ThreadMethod.waitTask(name,1000,countDownLatch);
			}
		}


    	/**スレッドが終了するまで（countDownメソッドが叩かれるまで）
    	 * このスレッドは待機状態になります。
    	 */
		try {
			countDownLatch.await();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		System.out.println("スレッド処理終了");
		System.out.println(mainQueuControl.getQueControl().linkedBlockingQueue.toString());

		//処理終了をキューにセットする
		try {
			//endキューを入れる
			mainQueuControl.getQueControl().linkedBlockingQueue.offer(MainQueuControl.end);
			//先頭（start）キューの取り出し
			mainQueuControl.getQueControl().linkedBlockingQueue.take();

			System.out.println(mainQueuControl.getQueControl().linkedBlockingQueue.toString());

		} catch (InterruptedException e) {
				e.printStackTrace();
		}

	}

}
