package frameTestAdv;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;

public class IVMain {

	JFrame frame;
	ImageView view1=new ImageView("src/frameTestAdv/images/BACK0.jpg");
//	ImageView view1=new ImageView();

	JScrollPane jspaine=new JScrollPane(view1);

	JMenuItem open=new JMenuItem("画像ファイルを開く");
	JMenuItem next=new JMenuItem("次の画像");
	JMenuItem prev=new JMenuItem("前の画像");
	JMenuItem exit=new JMenuItem("終了");

	JMenuItem menu1=new JMenuItem("アイコン");

	ImageIcon icon1=new ImageIcon("src/frameTestAdv/images/bikuri.gif");
	ImageIcon icon2=new ImageIcon("src/frameTestAdv/images/icon7.gif");

	IVMain(){

		frame=new JFrame("画像ビューワ");
		frame.add(jspaine);
		frame.setJMenuBar(buildMenu());

		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(700,400);
		frame.setVisible(true);
		frame.setLocationRelativeTo(null);

	}

	JMenuBar buildMenu() {

		JMenuBar bar=new JMenuBar();

		JMenu filemenu=new JMenu("ファイル");
		bar.add(filemenu);
		filemenu.add(open);
		filemenu.add(next);
		filemenu.add(prev);
		filemenu.add(exit);

		JMenu iconmenu=new JMenu("アイコンメニュ");
		bar.add(iconmenu);

		iconmenu.add(menu1);
		iconmenu.setIcon(icon2);	//足跡

		menu1.setIcon(icon1);	//ビックリマーク

		return bar;
	}

	public static void main(String[] args) {
		new IVMain();
	}

}
