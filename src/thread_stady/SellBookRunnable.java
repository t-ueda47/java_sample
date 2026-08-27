package thread_stady;

import java.util.List;

/**
 * 本を売る店員クラス
 * @author ueda
 *
 */
public class SellBookRunnable implements Runnable{

	/**	店員	*/
	private String saleMan;

	/** 売る対象となる本のリスト	*/
	private List<Book> bookList;

	/**
	 * コンストラクター
	 * @param saleMan
	 * @param bookList
	 */
	public SellBookRunnable(String saleMan, List<Book> bookList) {
		this.saleMan = saleMan;
		this.bookList = bookList;
	}

	/**
	 * 本を売る
	 */
	private void sellBook(Book book){

		/*	synchronizedを利用してスレッドの同期を取ります。
		 *  synchronized (book)でbookは他の店員に取られないように制御します。
		 *  これは、bookオブジェクトをロックし、同時に一つだけのスレッドにしかbookを取得させません。
		 *  ※クラスに複数のsynchronizedメソッドを定義した場合、実行中のsynchronizedメソッドが終るまで、
		 *  ほかのsynchronizedメソッドがブロック状態のままで実行されないことを注意しましょう。
		 *
		 */
        synchronized (book) {

        	//該当bookがtrueの場合
        	if(book.isSold()){
        		return;
        	//該当bookがfalseの場合
        	}else{
        		/* 他のスレッドに実行されるチャンスを
        		 * 与えるために0.5秒空けます。
        		 * 本を取った時点から売ったまでの時間。
        		 */
        		try {
        			Thread.sleep(500);
        		} catch (InterruptedException e) {
        			e.printStackTrace();
        		}

        		//売り出したとのフラグを設定
        		book.setSold(true);

        		System.out.println("[" + saleMan + "]" + book.getName() + " 売れました:"
                    + book.isSold() + ". by "
                    + Thread.currentThread().getName());
        	}

		}
	}

	/**
	 * 本の売れているか否かをチェックするために
	 * 本を順番で取り出して、synchronizedで保護された
	 * メソッドに送り出します。
	 */
	@Override
	public void run() {
		for(Book book : bookList){
			sellBook(book);
		}
	}






}
