//////////////////////////////////////////////
//											//
//				配列のコピー					//
//											//
//////////////////////////////////////////////////////////////
package ets;

import java.util.Arrays;

public class CloneHairetu2 {

	public static void main(String[] args) {
		    StringBuffer[] copyMoto = new StringBuffer[2];   //(1)
		    copyMoto[0] = new StringBuffer("Sunday");
		    copyMoto[1] = new StringBuffer("Monday");

		    StringBuffer[] copyMoto2 = new StringBuffer[2];   //(2)
		    copyMoto2[0] = new StringBuffer("Sunday");
		    copyMoto2[1] = new StringBuffer("Monday");

		    StringBuffer[] sr = new StringBuffer[2];   //(3)
		    StringBuffer[] sr2 = new StringBuffer[2];   //(4)

		    //cloneメソッドを使用し、配列のコピーを行います。
		    //sr = copyMoto.clone();   //(5)

		    sr =Arrays.copyOf(copyMoto,copyMoto2.length);

		    //forループを使用し、配列のコピーを行います。
		    for (int i=0; i < sr2.length; i++) {   //(6)
		      sr2[i] = new StringBuffer(copyMoto2[i].toString());
		    }

		    //シャローコピー、ディープコピーが同コピー元に影響を与えるか、
		    //コピー先のデータを変更しています。
		    sr[0] = sr[0].replace(0, 3, "Mon");   //(7)
		    sr2[0]= sr2[0].replace(0, 3, "Mon");   //(8)

		    System.out.println
		      ("cloneを使用されたcopyMoto[0]の値Sundayは" + copyMoto[0]);   //(9)
		    System.out.println
		      ("forでコピーしたcopyMoto2[0]の値Sundayは" + copyMoto2[0]);   //(10)

	}
}
/* これを、以下のようにArraysクラスのcopyOfメソッドを使うと、
ディープコピーとなり、配列の中身をコピーした別のオブジェクトとしてコピーしてくれるなので、
aaa配列の中身を書き換えても。bbb配列の中身は書き換わらない。

 *
 *
 *
 *
 *
 */



