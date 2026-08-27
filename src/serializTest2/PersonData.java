/****************************************************************************
 *
 * 『直列化（シリアライズ）と直列化復元（デシリアライズ）』
 *
 * 	オブジェクトをファイルなどに出力して保存することを直列化（シリアライズ）
 *	と言います。またシリアライズで記録したファイルの内容を読み取って
 *	オブジェクトを元通りに復元することを直列化復元（デシリアライズ）と言います。
 *
 * 	オブジェクトのある時点での状態をまるごと保存するので、スレッドに依存する
 * 	クラスやＯＳに依存するクラスなど直列化できないクラスも存在します。
 * 	そこで直列化可能なクラスは下のようにSerializableインターフェイスを実装し
 * 	なければなりません。
 *
 ****************************************************************************/

package serializTest2;
import java.io.*;

public class PersonData implements Serializable{
	/**
	 * 直列化するクラスにはシリアル番号をつける必要があります。
	 * 1Lという値は、フィールドやメソッドが変わってしまった時に
	 * 新しい番号（例えば2L）に変更します。変わってしまったというのは
	 * メソッドなら引数の構成や戻り値などが変わることです。処理のための
	 * ロジックを変更しただけならバージョン番号は同じで構いません。
	 */
	private static final long serialVersionUID=1L;

	private String name;
	private int age;

	public PersonData(){

	}

	public PersonData(String name,int age){
		this.name=name;
		this.age=age;
	}
//----------------------------------------------------------
	public String getName(){
		return name;
	}

	public int getAge(){
		return age;
	}
//----------------------------------------------------------
	public void setName(String name){
		this.name=name;
	}

	public void setAge(int age){
		this.age=age;
	}
}
