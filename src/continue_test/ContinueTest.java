package continue_test;

/**
 * continue文はbreak文と同じくfor文、while文、do..while文の
 * ブロック内で使用され、continue文が実行されると実行された位置から
 * ブロックの最後まで残りの処理をスキップします。
 * @author ueda
 *
 */

public class ContinueTest {

	public static void main(String[] args) {
		for (int i = 1; i < 10; i++){
			if (i % 2 == 0){
				//値が偶数の場合だけそれ以降の処理をスキップしています。
				continue;
			}
			System.out.println("i = " + i);
		}
	}

}
