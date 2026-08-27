package frameTestAdv2;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JToolBar;
import javax.swing.UIManager;

public class IVMain3 implements ActionListener{

	JFrame frame;
	ImageView view1=new ImageView("src/frameTestAdv2/images/BACK0.jpg");
	//ImageView view1=new ImageView();
	JScrollPane jspaine=new JScrollPane(view1);
	File curimage;
	File[] imagelist;
	JButton nextbtn=new JButton("次へ");
	JButton prevbtn=new JButton("前へ");

	JMenuItem open=new JMenuItem("画像ファイルを開く");
	JMenuItem next=new JMenuItem("次の画像");
	JMenuItem prev=new JMenuItem("前の画像");
	JMenuItem exit=new JMenuItem("終了");

	JMenuItem menu1=new JMenuItem("アイコン");

	ImageIcon icon1=new ImageIcon("src/frameTestAdv2/images/bikuri.gif");
	ImageIcon icon2=new ImageIcon("src/frameTestAdv2/images/icon7.gif");

	IVMain3(){

		//GUIをWindows風にする
		try {
			UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
		} catch (Exception e) {
			// TODO 自動生成された catch ブロック
			e.printStackTrace();
		}

		frame=new JFrame("画像ビューワ");
		frame.setLayout(new BorderLayout());	//レイアウトマネージャ

		frame.add(jspaine,BorderLayout.CENTER);	//画像をセンターに配置
		frame.setJMenuBar(buildMenu());

		JToolBar tbar=new JToolBar(JToolBar.HORIZONTAL);
		frame.add(tbar,BorderLayout.NORTH);
		tbar.add(nextbtn);		//次ボタンをツールバーに配置
		tbar.add(prevbtn);		//前ボタンをツールバーに配置
		tbar.setFloatable(true);	//ツールバー動かず

		nextbtn.addActionListener(this);		//アクションリスナとの関連づけ
		prevbtn.addActionListener(this);		//アクションリスナとの関連づけ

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
		new IVMain3();
	}

//--------------------------------------------------------
//ダイアログメニュー選択
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==exit){
			System.exit(0);
		}
		else if(e.getSource()==open){
			openImageFile();
		}
		else if(e.getSource()==prev||e.getSource()==prevbtn){
			File f=getSearchFile(false);
			if(f!=null){
				curimage=f;
				view1.openFile(curimage);
				view1.repaint();
				jspaine.revalidate();//スクロールバーの位置調整
			}
		}
		else if(e.getSource()==next||e.getSource()==nextbtn){
			File f=getSearchFile(true);
			if(f!=null){
				curimage=f;
				view1.openFile(curimage);
				view1.repaint();
				jspaine.revalidate();//スクロールバーの位置調整

			}
		}

	}
//--------------------------------------------------------
	void openImageFile(){
		File curdir=null;
		if(curimage!=null)curdir=curimage.getParentFile();
		JFileChooser chooser=new JFileChooser(curdir);
		chooser.setDialogTitle("画像を開く");	//ダイアログのタイトル
		chooser.setFileFilter(new ImageFilter());	//画像ファイル以外を表示しない

		//ダイアログを表示する
		int returnVal=chooser.showOpenDialog(frame);
		if(returnVal==JFileChooser.APPROVE_OPTION){
			curimage=chooser.getSelectedFile();
			view1.openFile(curimage);
			view1.repaint();
			jspaine.revalidate();

			new ImageFilter(false);
			File f=curimage.getParentFile(); //親フォルダを表すFileが返される
			imagelist=f.listFiles();

			//imagelist=curimage.getParentFile().listFiles(new ImageFilter(false));
		}
	}
//--------------------------------------------------------
//ファイル選択
	File getSearchFile(boolean next){
		if(curimage==null)return null;
		int t;
		for(t=0;t<imagelist.length;t++){
			if(imagelist[t].equals(curimage)==true)break;
		}
		if(t==imagelist.length)return null;	//見つからない
		if(next==true){
			if(t<imagelist.length-1)return imagelist[t+1];
		}else{
			if(t>0)return imagelist[t-1];
		}
		return null;
	}


//--------------------------------------------------------
}




