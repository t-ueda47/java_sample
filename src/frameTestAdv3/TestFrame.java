package frameTestAdv3;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JFrame;

public class TestFrame{

	JFrame fm=new JFrame();
	TestImage img=new TestImage();
	TestImage img2=new TestImage();


	TestFrame(){
		fm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fm.setSize(400,400);
		fm.setVisible(true);
		fm.setLayout(new BorderLayout());	//

		//コンポーネントの幅と高さを設定
		//img.setPreferredSize(new Dimension(250, 250));
		//img2.setPreferredSize(new Dimension(250, 250));

		fm.add(img,BorderLayout.WEST);
		fm.add(img2,BorderLayout.EAST);
	}

	public static void main(String[] args) {
		new TestFrame();
	}
}

/*
public class TestFrame extends JFrame{

	TestImage img=new TestImage();

	TestFrame(){
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(400,400);
		setVisible(true);
		setLayout(new BorderLayout());	//

		add(img);
	}

	public static void main(String[] args) {
		new TestFrame();
	}

}
*/
