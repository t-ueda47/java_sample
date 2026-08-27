/*
 * 配列同士のコピー（代入）は気をつけなければなりません。
 * その理由は配列は参照型であり、int型などの基本型ではないので、
 * 普通にコピーすれば、参照元が変化する危険性があります。
 *
 *
 */
package ets;

public class Hairetu {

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

		b=a;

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

		System.out.print("a[]:");
		for(int i=0;i<a.length;i++){
			System.out.print(a[i]);
			System.out.print(",");
		}
		System.out.println("");
		System.out.println("");

		System.out.println("このように何も触っていないはずの");
		System.out.println("配列a[]も同時に変化しました。");
		System.out.println("そうなんです。配列同士代入すれば、コピー先の値を");	//
		System.out.println("変えれば、元も変わってしまうので注意しなければなりません");	//
		System.out.println("");

		System.out.println("これは「b=a」の意味は、参照型では鍵をコピーしただけで");	//
		System.out.println("その部屋は１つのままだというわけです。");	//

	}
}
////////////////////////////////////////////////////////////////////////////////

