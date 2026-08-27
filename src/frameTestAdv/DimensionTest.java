package frameTestAdv;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;

public class DimensionTest extends JFrame{

	DimensionTest(){
		JLabel label = new JLabel("Dimensionテスト1");
		JLabel label2 = new JLabel("Dimensionテスト2");
		//ラベル（コンポーネント）のサイズ
		label.setPreferredSize(new Dimension(150, 50));
		label2.setPreferredSize(new Dimension(150, 50));
	    //ラベル（コンポーネント）が透明でない
	    label.setOpaque(true);
	    label2.setOpaque(true);
	    //コンポーネントの色
	    label.setBackground(Color.WHITE);
	    label2.setBackground(Color.RED);
	    //浮き出しエンボス
	    Border border=new BevelBorder(BevelBorder.RAISED);
	    label.setBorder(border);
	    //くぼみエンボス
	    Border border2=new BevelBorder(BevelBorder.LOWERED);
	    label2.setBorder(border2);

	    JPanel p = new JPanel();
	    JPanel p2 = new JPanel();
	    p.add(label);
	    p2.add(label2);
	    add(p, BorderLayout.WEST);
	    add(p2, BorderLayout.EAST);
	}

	public static void main(String[] args) {
		DimensionTest frame=new DimensionTest();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    frame.setBounds(100, 100, 600, 200);
	    frame.setTitle("タイトル");
	    frame.setVisible(true);
	  }
}
