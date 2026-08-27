package thread_stady;

/**
 * 本の名前と売れた否かを管理する２つの
 * エンティティを持ったクラス
 * @author ueda
 *
 */

public class Book {

	/** 本の名前	*/
	private String name;

	/** 売れたか否か	*/
	private boolean sold = false;

	/**
	 * コンストラクター
	 * @param name
	 */
	public Book(String name){
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isSold() {
		return sold;
	}

	public void setSold(boolean sold) {
		this.sold = sold;
	}





}
