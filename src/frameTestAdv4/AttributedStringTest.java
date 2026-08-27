/***************************************************************
 *
 *
 * 文字列の部分部分に色を指定する。
 *
 *
 ***************************************************************/

package frameTestAdv4;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.font.TextAttribute;
import java.text.AttributedCharacterIterator;
import java.text.AttributedString;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class AttributedStringTest extends JFrame{

	JFrame frame;

	private static final long serialVersionUID = 1L;

	public static void main(String[] args) {
		new AttributedStringTest();
	}

	AttributedStringTest(){
		frame=new JFrame("AttributedStringのテスト");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLayout(new BorderLayout());		//レイアウトマネージャ
		frame.setSize(300,300);						//解像度
		frame.setVisible(true);

		StringTest stringTest=new StringTest();
		frame.add(BorderLayout.CENTER,stringTest);	//文字を書いたパネルをセンターに配置

	}
}

class StringTest extends JPanel{

	AttributedString str;
	Font font;						//フォントの設定
	final int FONT_SIZE=26;

	private static final long serialVersionUID = 1L;

	@Override
	public void paintComponent(Graphics g) {
        super.paintComponent(g);
        String mozi="文字列のテストです";
        int num=mozi.length();

        str=new AttributedString(mozi);

        //フォントの種類、フォントサイズの設定
        font=new Font("Serif",Font.BOLD,FONT_SIZE);		//明朝系

        //フォントの基本アトリビュートセット
        str.addAttribute(TextAttribute.FONT,font);

        //色のアトリビュートセット１（文字0～3の範囲まで赤）
        str.addAttribute(TextAttribute.FOREGROUND,Color.RED,0,3);

        //色のアトリビュートセット２(文字4～最後)
        str.addAttribute(TextAttribute.FOREGROUND,new Color(0xffffff00),4,num);

         //CharacterIteratorを取得し描画
        AttributedCharacterIterator str2 = str.getIterator();

        //通常のdrawStringで文字を描画
        g.drawString(str2,10,50);

	}
}
/*********************************************************************************
 * ※注意：文字の指定では●文字から●文字の範囲ということです。
 *
 *	マルチフォントは、通常のテキスト値を扱うStringではなく、java.textパッケージの
 *	AttributedStringクラスを利用します。これは、文字通りアトリビュート（属性）を
 *	持ったStringを作成するためのクラスです。引数にString値を指定してインスタンスを生成し、
 *	それからマルチフォントに関する各種の属性を追加していきます。
 *	属性の追加は、次のメソッドを利用します。
 *	[AttributedString].addAttribute([TextAttribute], [Object], 開始位置, 終了位置 );
 *
 *	■[TextAttribute]追加する属性の種類を示すもの
 *	■[Object]属性として追加するオブジェクト
 *	■開始位置, 終了位置その属性を適用するテキストの範囲（int値）
 *
 */

