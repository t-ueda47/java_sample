package thread_stady;

import java.util.ArrayList;
import java.util.List;

/**
 * ２人の店員が２０冊の本を売るプログラム
 * 条件としては、すでにほかの店員に売り出された本は売り出す
 * ことができません。
 * @author ueda
 *
 */

public class MainClass {

	/**
	 * マルチスレッドで「本を売る」ことをシミュレート
	 * @param args
	 */
	public static void main(String[] args) {

		callSellBookRunnable();

	}

	/**
	 * 本を売る
	 * @return
	 */
	public static void callSellBookRunnable(){

		List<Book> bookList = getBookListForSale();

		//店員１
		Thread sellManA = new Thread(new SellBookRunnable("店員１",bookList));

		sellManA.start();

		//店員２
		Thread sellManB = new Thread(new SellBookRunnable("店員２",bookList));

		sellManB.start();

	}

	/**
	 * 売る対象となる本リストの作成
	 */
	public static List<Book> getBookListForSale(){
		List<Book> bookList = new ArrayList<Book>();
		for(int i=0; i<20 ;i++){
			Book book = new Book("Book"+i);
			bookList.add(book);
		}

		return bookList;
	}

}
