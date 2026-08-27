package frameTestAdv3;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GraphicsConfiguration;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JToolBar;
import javax.swing.UIManager;

public class SlideMain implements ActionListener{

	JFrame frame;
	ImageView2D view1=new ImageView2D("src/frameTestAdv2/images/BACK0.jpg");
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

	GraphicsDevice sdevice;
	JCheckBoxMenuItem fullscrcom=new JCheckBoxMenuItem("フルスクリーン表示");

	JMenuItem slidecom=new JMenuItem("スライドショー");
	JFrame frame2;
	ImageView2D view2=new ImageView2D("src/frameTestAdv2/images/BACK0.jpg");
	JScrollPane jspane2=new JScrollPane(view2);
	JButton stoptb=new JButton(new ImageIcon(getClass().getResource("images/icon7.gif")));
	boolean isplayslide=false;


	SlideMain(){

		//GUIをWindows風にする
		try {
			UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
		} catch (Exception e) {
			// TODO 自動生成された catch ブロック
			e.printStackTrace();
		}

		//デバイスの取得とウィンドウの作成
		GraphicsEnvironment ge=GraphicsEnvironment.getLocalGraphicsEnvironment();
		sdevice=ge.getDefaultScreenDevice();
		GraphicsConfiguration gc=sdevice.getDefaultConfiguration();

		frame=new JFrame("スライドショー",gc);
		//frame=new JFrame("画像ビューワ");
		frame.setLayout(new BorderLayout());	//レイアウトマネージャ

		frame.add(jspaine,BorderLayout.CENTER);	//画像をセンターに配置
		frame.setJMenuBar(buildMenu());

		JToolBar tbar=new JToolBar(JToolBar.HORIZONTAL);
		frame.add(tbar,BorderLayout.NORTH);
		tbar.add(nextbtn);		//次ボタンをツールバーに配置
		tbar.add(prevbtn);		//前ボタンをツールバーに配置
		tbar.setFloatable(false);	//ツールバー動かず

		nextbtn.addActionListener(this);		//アクションリスナとの関連づけ
		prevbtn.addActionListener(this);		//アクションリスナとの関連づけ

		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(700,400);
		frame.setVisible(true);
		frame.setLocationRelativeTo(null);

		//スライドショー用ウィンドウ
		frame2=new JFrame(gc);					//タイトルバーは無し
		frame2.setLayout(new BorderLayout());
		frame2.add(jspane2,BorderLayout.CENTER);
		JToolBar tbar2=new JToolBar();			//ツールバーを作成
		frame2.add(tbar2,BorderLayout.NORTH);
		tbar2.add(stoptb);						//ツールバーを貼り付け
		tbar2.setBackground(Color.BLACK);		//ツールバーの背景色
		tbar2.setFloatable(false);				//ツールバーが移動出来るか否か
		stoptb.addActionListener(this);					//ツールボタン設定
		stoptb.setBackground(new Color(255,0,255,80));	//ツールボタンの背景
		frame2.setUndecorated(true);			//タイトルバーを表示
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

		JMenu extmenu=new JMenu("拡張");
		bar.add(extmenu);
		extmenu.add(fullscrcom);
		fullscrcom.addActionListener(this);

		extmenu.add(slidecom);
		slidecom.addActionListener(this);

		return bar;
	}

	public static void main(String[] args) {
		new SlideMain();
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
		else if(e.getSource()==fullscrcom){
			//ボタンの状態を返すisSelectedメソッド
			setFullScreen(fullscrcom.isSelected());		//AbstractButtonから継承されたメソッド
		}
		else if(e.getSource()==slidecom){
			startSlideShow(true);
		}
		else if(e.getSource()==stoptb){
			startSlideShow(false);
		}
	}
//--------------------------------------------------------
//スライドショー用に画面の構成を変更する
	void startSlideShow(boolean start){
		if(start==true){
			frame.dispose();						//元画面を隠す
			sdevice.setFullScreenWindow(frame2);	//スライドショー用の画面をフルスクリーン
			//setFullScreen(true);					//フルスクリーン用のメソッドを呼び出す
			frame2.setVisible(true);				//スライドショー用の画面を表示
			if(curimage!=null)view2.openFile(curimage);
			view2.repaint();						//再描画
			jspane2.revalidate();					//スクロールバーの位置を調整
			isplayslide=true;
		}else{
			isplayslide=false;
			frame2.dispose();						//スライドショー用の画面を隠す
			sdevice.setFullScreenWindow(null);		//画面をフルスクリーン
			setFullScreen(false);					//フルスクリーン用のメソッドを呼び出す
			frame.setVisible(true);
		}
	}
//--------------------------------------------------------
	void setFullScreen(boolean full) {
		if(full==true){
			frame.dispose();				//ウィンドウ無効化。タイトルバーを消す。
			frame.setUndecorated(true);		//タイトルバーを隠す
			sdevice.setFullScreenWindow(frame);
			frame.setVisible(true);			//再描画
		}else{
			frame.dispose();					//ウィンドウ無効化。タイトルバーを消す。
			frame.setUndecorated(false);		//タイトルバーを表示
			sdevice.setFullScreenWindow(null);
			frame.setVisible(true);			//再描画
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




