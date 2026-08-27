package frameTestAdv;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class IVMain2 implements ActionListener{

	JFrame frame;
	ImageView view1=new ImageView("src/frameTestAdv/images/BACK0.jpg");
	//ImageView view1=new ImageView();
	JScrollPane jspaine=new JScrollPane(view1);
	File curimage;

	JMenuItem open=new JMenuItem("画像ファイルを開く");
	JMenuItem next=new JMenuItem("次の画像");
	JMenuItem prev=new JMenuItem("前の画像");
	JMenuItem exit=new JMenuItem("終了");

	JMenuItem menu1=new JMenuItem("アイコン");

	ImageIcon icon1=new ImageIcon("src/frameTestAdv/images/bikuri.gif");
	ImageIcon icon2=new ImageIcon("src/frameTestAdv/images/icon7.gif");

	IVMain2(){

		//GUIをWindows風にする
		try {
			UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
		} catch (Exception e) {
			// TODO 自動生成された catch ブロック
			e.printStackTrace();
		}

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
		open.addActionListener(this);

		filemenu.add(next);
		next.addActionListener(this);

		filemenu.add(prev);
		prev.addActionListener(this);

		filemenu.add(exit);
		exit.addActionListener(this);

		JMenu iconmenu=new JMenu("アイコンメニュ");
		bar.add(iconmenu);

		iconmenu.add(menu1);
		menu1.addActionListener(this);
		iconmenu.setIcon(icon2);	//足跡

		menu1.setIcon(icon1);	//ビックリマーク

		return bar;
	}

	public static void main(String[] args) {
		new IVMain2();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==exit){
			System.exit(0);
		}
		else if(e.getSource()==open){
			System.out.println("OPEN");
			openImageFile();
		}
	}

	void openImageFile(){
		File curdir=null;
		if(curimage!=null)curdir=curimage.getParentFile();
		JFileChooser chooser=new JFileChooser(curdir);
		chooser.setDialogTitle("画像を開く");	//ダイアログのタイトル
		//ダイアログを表示する
		int returnVal=chooser.showOpenDialog(frame);
		if(returnVal==JFileChooser.APPROVE_OPTION){
			curimage=chooser.getSelectedFile();
			view1.openFile(curimage);
			view1.repaint();
			jspaine.revalidate();
		}
	}

}




