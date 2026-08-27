/*
 * それでは配列をコピーしたい場合にはどうすれば良いのでしょうか。
 * 方法は１つあります。Hairetuの途中までプログラムを同じにして、
 * それを調べてみましょう。
 *
 */
package ets;

public class Hairetu2 {

	public static void main(String[] args) {
		int[] a={20,30,40,80};

		System.out.println("int型の配列a[]を作成しました。");
		System.out.println("a[]の中身を見てみましょう。");

		System.out.print("a[]:");
		for(int i=0;i<a.length;i++){
			System.out.print(a[i]);
			System.out.print(",");
		}
		System.out.println("");
		System.out.println("");

		int[] b=new int[a.length];
		System.out.println("int型の配列bを作成します。まだ中身は指定してません。");
		System.out.println("配列bの中身を、配列aと同じにしたいので代入します。");
		System.out.println("ここで先程は「b=a」としましたが、正しい方法で試してみます。");

		//重要★
		for(int i=0;i<a.length;i++){
			b[i]=a[i];
		}

		System.out.println("");
		System.out.println("b[]の中身を見てみましょう。");
		System.out.print("b[]:");
		for(int i=0;i<b.length;i++){
			System.out.print(b[i]);
			System.out.print(",");
		}
		System.out.println("");
		System.out.println("配列bの中身とaは同じことが分かります。");
		System.out.println("");

		System.out.println("配列bの一番目を変えたいので20から10000にします。");

		b[0]=10000;

		System.out.println("配列bの中身を見てみましょう。");

		System.out.print("b[]:");
		for(int i=0;i<b.length;i++){
			System.out.print(b[i]);
			System.out.print(",");
		}
		System.out.println("");
		System.out.println("");

		System.out.println("ちゃんと変化しましたが、ここで配列aを見てみましょう");
		System.out.println("プログラムHairetuでは、配列aも同時に変化しました。");

		System.out.print("a[]:");
		for(int i=0;i<a.length;i++){
			System.out.print(a[i]);
			System.out.print(",");
		}
		System.out.println("");
		System.out.println("");

		System.out.println("配列a[]は変化ありません。");
		System.out.println("これは鍵も２つ（aとb）、部屋も２つ用意されたことを");	//
		System.out.println("意味しています。");	//
		System.out.println("");

		System.out.println("配列同士をコピーしたい場合には、今回のような方法を");	//
		System.out.println("必ず取る必要があることを覚えておきましょう。");	//
		System.out.println("");


	}
}
////////////////////////////////////////////////////////////////////////////////

