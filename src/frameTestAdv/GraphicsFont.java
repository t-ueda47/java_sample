package frameTestAdv;

import javax.swing.JFrame;
import javax.swing.JScrollPane;

public class GraphicsFont{
	JFrame frame;
	Image img=new Image();
	JScrollPane jspaine=new JScrollPane(img);

	GraphicsFont(){
		frame=new JFrame();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(280,360);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		frame.add(jspaine);
	}
	public static void main(String[] args) {
		GraphicsFont a=new GraphicsFont();
	}
}


