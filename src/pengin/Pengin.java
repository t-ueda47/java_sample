package pengin;

import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.awt.image.PixelGrabber;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.JFrame;

public class Pengin extends JFrame implements Runnable,KeyListener{
	private static final int FILE_NUM =16;
	static Pengin obj;

	ArrayList<BufferedImage> f_wolk=new ArrayList<BufferedImage>();
	ArrayList<BufferedImage> b_wolk=new ArrayList<BufferedImage>();
	ArrayList<BufferedImage> l_wolk=new ArrayList<BufferedImage>();
	ArrayList<BufferedImage> r_wolk=new ArrayList<BufferedImage>();

	private static final int  F_WOLK=0;		//前歩き
	private static final int  L_WOLK=1;		//左歩き
	private static final int  R_WOLK=2;		//右歩き
	private static final int  B_WOLK=3;		//後ろ歩き

	BufferedImage bgimg;		//背景
	BufferedImage atariImg;		//白黒用背景

	BufferStrategy buffer;		//ダブルバッファ

	int ax=300,ay=200;	//キャラクターの座標
	int xspd=1;			//移動値X
	int yspd=1;			//移動値Y

	static int g_pattern=0;	//画像パターン（枚目）

	int C_SIZE=36;		//キャラクターサイズ
	int MOTION=0;		//現在のモーション
	int REVICE=3;		//移動補正値

	int[] attribute;	//0が通れない。1が通れる
	int[][] x_y;		//x,y座標用
//	Point[] xy;

	boolean animThread;		//アニメーションスレッド
	int grp_count=0;		//グラフィックパターン切り替え用変数

//----------------------------------------------------------------------------
	Pengin(){

		String name="";
		//画像ファイルの読み込み
		try {
			bgimg=ImageIO.read(this.getClass().
					getResource("map0.jpg"));

			atariImg=ImageIO.read(this.getClass().
					getResource("atari_05.png"));

			attribute();
			for(int n=0;n<4;n++){
			for(int i=0;i<FILE_NUM;i++){

				if(n==0)name="f";
				if(n==1)name="l";
				if(n==2)name="r";
				if(n==3)name="b";

				BufferedImage a=ImageIO.read(this.getClass().
						getResource("images/"+name+"_wolk/"+name+"_wolk"+i+".gif"));

				if(n==0)f_wolk.add(a);
				if(n==1)l_wolk.add(a);
				if(n==2)r_wolk.add(a);
				if(n==3)b_wolk.add(a);

				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		addKeyListener(this);		//
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(620,500);
		setLocationRelativeTo(null);
		setVisible(true);

		// バッファ作成
		this.setIgnoreRepaint(true);
		this.createBufferStrategy(2);
		this.buffer = this.getBufferStrategy();
	}
//----------------------------------------------------------------------------
	public void paint(int g_pattern){
		if (buffer.contentsLost() == false) {//バッファ消失チェック

		Graphics g = buffer.getDrawGraphics();

		g.drawImage(bgimg,0,0,this);	//背景
		if(MOTION==F_WOLK)
		g.drawImage(f_wolk.get(g_pattern),ax,ay,this);	//キャラ
		else if(MOTION==B_WOLK)
			g.drawImage(b_wolk.get(g_pattern),ax,ay,this);	//キャラ
		else if(MOTION==L_WOLK)
			g.drawImage(l_wolk.get(g_pattern),ax,ay,this);	//キャラ
		else if(MOTION==R_WOLK)
			g.drawImage(r_wolk.get(g_pattern),ax,ay,this);	//キャラ
		}
		buffer.show();
	}
//----------------------------------------------------------------------------
	public static void main(String[] args) {
		obj=new Pengin();
		//Thread th=new Thread(obj);
		//animThread=true;
		//th.start();

		obj.paint(0);
		obj.MOTION=F_WOLK;
	}
//----------------------------------------------------------------------------
	@Override
	public void run() {
		//int grp_count=0;		//グラフィックパターン切り替え用変数
		while(animThread){
			paint(g_pattern);	//anim

			try{
				Thread.sleep(5);
			}
			catch(InterruptedException e){
			}
			move();
			grp_count++;
			if(grp_count==3){	//30msecでパターン切り替え
				g_pattern++;
				if(g_pattern==15)g_pattern=0;
				grp_count=0;
			}
		}
	}
//----------------------------------------------------------------------------
	@Override
	public void keyPressed(KeyEvent e) {

		if(e.getKeyCode()==KeyEvent.VK_UP){		//↑が押されたとき
			System.out.println("↑");
			MOTION=B_WOLK;
		}
		if(e.getKeyCode()==KeyEvent.VK_DOWN){	//
			System.out.println("↓");
			MOTION=F_WOLK;
		}
		if(e.getKeyCode()==KeyEvent.VK_RIGHT){	//
			System.out.println("→");
			MOTION=R_WOLK;
		}
		if(e.getKeyCode()==KeyEvent.VK_LEFT){	//
			System.out.println("←");
			MOTION=L_WOLK;
		}
		if(e.getKeyCode()==KeyEvent.VK_SPACE){	//
			System.out.println("スペース");
		}
		if(!animThread){
			Thread th=new Thread(obj);
			animThread=true;
			th.start();
		}
	}

	@Override
	public void keyTyped(KeyEvent e) {
	}

	@Override
	public void keyReleased(KeyEvent e) {
		animThread=false;
	}
//-----------------------------------------------------------
	public void move(){
		//if(MOTION==B_WOLK)ay=ay-yspd;
		//if(MOTION==F_WOLK)ay=ay+yspd;
		//if(MOTION==L_WOLK)ax=ax-xspd;
		//if(MOTION==R_WOLK)ax=ax+xspd;
		if(MOTION==F_WOLK){		//前歩き（左下&右下座標check）
			if(x_y[ax+REVICE][(ay+C_SIZE)+yspd]==1){
				if(x_y[ax+C_SIZE-REVICE][(ay+C_SIZE)+yspd]==1){
					ay=ay+yspd;
				}
			}
		}
		if(MOTION==L_WOLK){		//左歩き（左上&左下座標check）
			if(x_y[ax-xspd][ay+REVICE]==1){
				if(x_y[ax-xspd][ay+C_SIZE-REVICE]==1){
					ax=ax-xspd;
				}
			}
		}
		if(MOTION==R_WOLK){		//右歩き（右上&右下座標check）
			if(x_y[(ax+C_SIZE)+xspd][ay+REVICE]==1){
				if(x_y[(ax+C_SIZE)+xspd][ay+C_SIZE-REVICE]==1){
					ax=ax+xspd;
				}
			}
		}
		if(MOTION==B_WOLK){		//後ろ歩き（左上&右上座標check）
			if(x_y[ax+REVICE][ay-yspd]==1){
				if(x_y[ax+C_SIZE-REVICE][ay-yspd]==1){
					ay=ay-yspd;
				}
			}
		}
	}
//-----------------------------------------------------------
	public void attribute(){

		PixelGrabber pg;
		int bgWidth,bgHeight;		//横幅＋縦
		int sell_size=20;			//１セルのサイズ
		int all_sell_num;			//総セル数
		int line_num;				//横セル数。

		bgHeight=atariImg.getHeight(this);			//画像の縦ピクセル
		bgWidth=atariImg.getWidth(this);			//画像の横ピクセル
		all_sell_num=bgWidth*bgHeight/sell_size;	//総セル数

		attribute=new int[bgWidth*bgHeight];//各ピクセル毎のアトリビュート配列
		x_y=new int[bgWidth][bgHeight];		//ピクセルの座標配列

		line_num=bgWidth/sell_size;	//20*20を１セルにした時の横セル数

		System.out.println("横＊縦："+bgWidth+"*"+bgHeight);
		System.out.println("横セル数(line_num)："+line_num);
		System.out.println("総セル数(all_sell_num)："+all_sell_num);

		//画像のピクセル情報を取得
		pg = new PixelGrabber(atariImg,0,0,bgWidth,bgHeight,true);

		try{
			pg.grabPixels();
			}
		catch (InterruptedException e){ }

		int px[]=(int[])pg.getPixels();
		//-------------------------------------------------------------------------
		//デバック表示用
		int j=1;	//横セルナンバー
			for(int i=0;i<px.length;i=i+sell_size,j++){

				if(px[i]==-16777216){			//ピクセルの色が黒
					System.out.print("□");
				}
				else if(px[i]==-1){			//ピクセルの色が白
					System.out.print("■");
				}
				else{
					System.out.print("？"+",");
				}

				if(j==line_num){						//右端セルまで行ったらリターン
					System.out.print(j+":");
					System.out.print(i+",");
					System.out.print("\n");
					i=i+(sell_size*line_num)*(sell_size-1);	//
					j=0;	//上で+1されるので0にしている
				}
			}
		//-------------------------------------------------------------------------
			for(int m=0;m<px.length;m++){
				if(px[m]==-16777216){			//ピクセルの色が黒
					attribute[m]=0;				//通れない
				}
				else if(px[m]==-1){				//ピクセルの色が白
					attribute[m]=1;				//通れる
				}
				else{
				}
				x_y[m%620][m/620]=attribute[m];
			}
	}




}
