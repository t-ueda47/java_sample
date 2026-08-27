//////////////////////////////////////////////
//											//
//				配列のコピー					//
//											//
//////////////////////////////////////////////////////////////
package ets;

public class CloneHairetu {

	public static void main(String[] args) {
		int[] a={20,30,40,80};

		System.out.println("int型の配列a[]を作成します。");
		System.out.print("a[]:");

		for(int i=0;i<a.length;i++){
			System.out.print(a[i]);
			System.out.print(",");
		}

		System.out.println("");
		System.out.println("");
		System.out.println("int型の配列b[]を作成して、配列aをcloneでコピー");
		System.out.println("<int[]b=a.clone>");

		int[] b=a.clone();		//配列aのクローン作成

		System.out.println("");
		System.out.println("b[2]に1000,b[3]に2000を代入します>");

		b[2]=1000;				//
		b[3]=2000;				//

		System.out.println("");
		System.out.println("b[]の中身を見てみましょう。");
		System.out.print("b[]:");
		for(int i=0;i<b.length;i++){
			System.out.print(b[i]);
			System.out.print(",");
		}
		System.out.println("");
		System.out.println("３番目と４番目がキチンと変化していますね。");

		System.out.println("");

		System.out.println("次にa[]の中身を見てみましょう。");

		System.out.print("a[]:");
		for(int i=0;i<a.length;i++){
			System.out.print(a[i]);
			System.out.print(",");
		}

		System.out.println("");
		System.out.println("問題ありませんね。");

		System.out.println("");
		System.out.println("次に新しい配列xs[]を作成して、それに配列aを代入しましょう");
		System.out.println("<int[]xs=a>");

		int[] xs = a;		//シャローコピー（コピー先の値が変われば、元も変わる）

		System.out.println("配列xs[0]に10000を代入してみましょう");

		System.out.println("<xs[0]=10000>");
		xs[0]=10000;		//ｺﾋﾟー先のxs[0]を変化させる

		System.out.println("配列xsの中身を見てみましょう。");

		System.out.print("xs[]:");
		for(int i=0;i<xs.length;i++){
			System.out.print(xs[i]);
			System.out.print(",");
		}

		System.out.println("");
		System.out.println("");
		System.out.println("１番目が1000になっています。問題ありませんね。");
		System.out.println("");
		System.out.println("");
		System.out.println("aの配列の中身を見てみましょう");

		System.out.print("a[]:");
		for(int i=0;i<a.length;i++){
			System.out.print(a[i]);
			System.out.print(",");
		}
		System.out.println("");

		System.out.println("a[0]が変わっています！");	//

		System.out.println("そうなんです。配列同士代入すれば、コピー先の値を");	//
		System.out.println("変えれば、元も変わってしまうので注意しなければなりません");	//

	}
}
////////////////////////////////////////////////////////////////////////////////
/*
 シャローコピー（shallowコピー）
　コピー先のオブジェクトに対し、そのオブジェクトの参照情報のみ複写する方法です。
　つまりコピー元、コピー先とも同じオブジェクトを参照しています。
　コピー先のオブジェクトの値を変更するとコピー元のオブジェクトの値も変更されます。

 ディープコピー（deepコピー）
　コピー先のオブジェクトに対し、参照情報だけでなくオブジェクトの実体も複写す

 */

