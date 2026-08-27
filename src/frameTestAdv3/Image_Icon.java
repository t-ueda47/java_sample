package frameTestAdv3;

import java.awt.BorderLayout;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Image_Icon{

	JFrame frame;
	ImageIcon icon1;
	ImageIcon icon2;
	JLabel label,label2;

	Image_Icon(){
		frame=new JFrame();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(200,200);

		icon1=new ImageIcon("src/frameTestAdv3/images/pen1_20.gif");
		icon2=new ImageIcon("src/frameTestAdv3/images/pen1_20.gif");

		label=new JLabel(icon1);
		label2=new JLabel(icon2);

		frame.setLayout(new BorderLayout());

		frame.add(label,BorderLayout.NORTH);
		frame.add(BorderLayout.SOUTH,label2);

		frame.setVisible(true);

	}

	public static void main(String[] args) {
		new Image_Icon();

	}

}
