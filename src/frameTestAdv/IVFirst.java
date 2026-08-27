package frameTestAdv;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

//IVMain初期バージョン
public class IVFirst {
	JFrame frame1;
	ImageView view1=new ImageView("src/frameTestAdv/images/BACK0.jpg");
	ImageView view2=new ImageView("src/frameTestAdv/images/D0.GIF");

	IVFirst(){

		frame1=new JFrame("ラベルのテスト");
		frame1.setLayout(new BorderLayout());	//
		frame1.add(view1,BorderLayout.NORTH);
		frame1.add(view2,BorderLayout.SOUTH);
		frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame1.setSize(700,700);
		frame1.setVisible(true);
		frame1.setLocationRelativeTo(null);
	}

	public static void main(String[] args) {
		new IVFirst();
	}

}
