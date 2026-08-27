package neko;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

import javax.imageio.ImageIO;
import javax.swing.JFrame;


///////////////////////////////////////////////////////////////////
public class NekoAnim extends JFrame implements Runnable{
	private static final int FILE_NUM =11;
	static NekoAnim obj;

	ArrayList<BufferedImage> img_chara=new ArrayList<BufferedImage>();
	private static final int X=480;			//画面横サイズ
	private static final int Y=300;			//画面縦サイズ
	private static final int LR_RUN=0;		//左→右走り
	private static final int STOP=1;		//停止
	private static final int RL_RUN=2;		//右→左走り
	private static final int FLASH=3;		//閃き
	private static final int YAWN=4;		//あくび
	private static final int GROOMING=5;	//毛づくろい
	private static final int SLEEP=6;		//睡眠

	int gazouX=32;		//画像の大きさ
	int ACT=STOP;		//行動の種類
	int ax=200;			//画像の現在座標
	int gazou=0;		//画像の種類
	int xspd=10;		//x軸の移動スピード
	int STRESS=0;		//疲労
	int B_ACT;			//前の行動

	Font font;
	BufferedImage bg;
	BufferStrategy buffer;		//ダブルバッファ
	MoziCenter mozi;			//文字センタリングクラス
	boolean click=false;		//クリックしたか否か
//----------------------------
	NekoAnim(){
		//フォントの設定
		font=new Font("Serif",Font.PLAIN,24);
		mozi=new MoziCenter(X,24);
		//画像ファイルの読み込み
		try {
			for(int i=0;i<FILE_NUM;i++){
				BufferedImage a=ImageIO.read(this.getClass().
						getResource("neko/neko"+i+".gif"));
				img_chara.add(a);
				bg=ImageIO.read(this.getClass().
						getResource("neko/bgimg.png"));

			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		//マウスとキーボード
		this.addMouseListener(new GameMouseAdapter());

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(X,Y);
		setLocationRelativeTo(null);
		setVisible(true);

		// バッファ作成
		this.setIgnoreRepaint(true);
		this.createBufferStrategy(2);
		this.buffer = this.getBufferStrategy();

	}
//----------------------------------------------------------------
	public void paint(){
		if (buffer.contentsLost() == false) {//バッファ消失チェック

			Graphics g = buffer.getDrawGraphics();
			//Graphics g=getGraphics();
			g.drawImage(bg,0,0,this);	//背景表示
			g.setColor(Color.WHITE);
			g.fillRect(0,200,X,180);	//

			g.setFont(font);
			g.setColor(Color.BLACK);

			if(click){
				String str="「呼んだ？」";
				int moziX=mozi.centering(str.length());
				g.drawString(str,moziX,220);
				if(ACT!=STOP)click=false;
			}

			g.drawImage(img_chara.get(gazou),ax,70,this);
			System.out.println("ACT:"+ACT);
			System.out.println("click:"+click);
			System.out.println("STRESS:"+STRESS);

			g.dispose();
			buffer.show();
		}
	}
//----------------------------------------------------------------
	public static void main(String[] args) {
		obj=new NekoAnim();
		Thread th=new Thread(obj);
		th.start();
	}
//----------------------------------------------------------------
	@Override
	public void run() {
		while(true){
			//-----------------------------------------
			if(ACT==LR_RUN){	//左→右走り
				if(gazou==0)gazou=1;
				else gazou=0;
				runAction();	//移動
				paint();
				try{
					Thread.sleep(100);
				}
				catch(InterruptedException e){
				}
			}
			//-----------------------------------------
			if(ACT==RL_RUN){	//右→左走り
				if(gazou==9)gazou=10;
				else gazou=9;
				runAction();	//移動
				paint();		//描画
				try{
					Thread.sleep(100);
				}
				catch(InterruptedException e){
				}
			}
			//-----------------------------------------
			if(ACT==FLASH){		//閃き
				gazou=3;
				paint();
				try{
					Thread.sleep(2000);
					}
				catch(InterruptedException e){
				}
			}
			//-----------------------------------------
			if(ACT==YAWN){		//鳴く（あくび）
				gazou=4;
				paint();
				try{
					Thread.sleep(2000);
					}
				catch(InterruptedException e){
				}
			}
			//-----------------------------------------
			if(ACT==GROOMING){		//毛づくろい
				if(gazou==5)gazou=6;
				else gazou=5;
				paint();
				try{
					Thread.sleep(500);
					}
				catch(InterruptedException e){
				}
			}
			//-----------------------------------------
			if(ACT==SLEEP){			//睡眠
				if(gazou==7)gazou=8;
				else gazou=7;
				paint();
				try{
					Thread.sleep(1000);
					}
				catch(InterruptedException e){
				}
			}
			//-----------------------------------------
			if(ACT==STOP){			//停止
				gazou=2;
				paint();
				try{
					Thread.sleep(2000);
					}
				catch(InterruptedException e){
				}
			}
		cat_action();
		}
	}
//-----------------------------------------------------
//行動ルーチン
	public void cat_action(){

		switch(ACT){
			case LR_RUN:	//前の状態が右走

				if(STRESS>X)	//ストレス：480以上
					ACT=action(20,80,0,0,0,0,0);		//右走,停止,左走,閃,鳴く,毛,眠
				else
					ACT=action(95,5,0,0,0,0,0);			//右走,停止,左走,閃,鳴く,毛,眠
				break;
			//----------------------------------
			case STOP:		//前の状態が停止
				if(ax>(2*X/3)){
					ACT=action(0,20,80,0,0,0,0);		//右走,停止,左走,閃,鳴く,毛,眠
				}
				else if(ax<(1*X/3)){
					ACT=action(80,20,0,0,0,0,0);		//右走,停止,左走,閃,鳴く,毛,眠
				}

				if(STRESS>=2*X)							//ストレスが960以上
					ACT=action(5,20,5,0,0,40,30);		//右走,停止,左走,閃,鳴く,毛,眠
				else if(STRESS>=X&&STRESS<2*X)			//ストレスが480以上960未満
					ACT=action(10,30,10,10,20,20,0);	//右走,停止,左走,閃,鳴く,毛,眠
				else									//ストレスが480未満
					ACT=action(15,30,15,10,20,10,0);	//右走,停止,左走,閃,鳴く,毛,眠
				break;
			//----------------------------------
			case RL_RUN:	//前の状態が左走
				if(STRESS>X)	//ストレス480以上
					ACT=action(0,80,20,0,0,0,0);		//右走,停止,左走,閃,鳴く,毛,眠
				else
					ACT=action(0,5,95,0,0,0,0);		//右走,停止,左走,閃,鳴く,毛,眠
				break;
			//----------------------------------
			case FLASH:		//前の状態が閃き
				ACT=action(20,10,20,0,30,20,0);		//右走,停止,左走,閃,鳴く,毛,眠
				break;
			//----------------------------------
			case YAWN:		//鳴く
				ACT=action(10,20,10,0,0,40,20);		//右走,停止,左走,閃,鳴く,毛,眠
				break;
			//----------------------------------
			case GROOMING:	//毛づくろい
				ACT=action(0,5,0,0,0,90,5);			//右走,停止,左走,閃,鳴く,毛,眠
				break;
			//----------------------------------
			case SLEEP:		//睡眠
				ACT=action(0,5,0,0,0,0,95);			//右走,停止,左走,閃,鳴く,毛,眠
				break;
			default:
				break;
		}
	}

//-----------------------------------------------------
//ランダム発生
	//ACT=action(20,10,20,0,30,20,0);
	public int action(int a,int b,int c,int d,int e,int f,int g){
		int a_prb;			//左→右走りの確率の範囲
		int b_prb;			//停止の確率の範囲
		int c_prb;			//右→左走りの確率の範囲
		int d_prb;			//閃きの確率の範囲
		int e_prb;			//鳴く確率の範囲
		int f_prb;			//毛づくろいの確率の範囲
		int g_prb;			//睡眠の確率の範囲

		int act_no=0;

	//-----------------------------------------------------------------
			a_prb=a;			//確率（1～a/100）
			b_prb=a+b;			//確率（a～b/100）
			c_prb=a+b+c;		//確率（b～c/100）
			d_prb=a+b+c+d;		//
			e_prb=a+b+c+d+e;
			f_prb=a+b+c+d+e+f;
			g_prb=a+b+c+d+e+f+g;

			//Randomクラスのインスタンス化
			Random randnum =new Random();
			int ran=(1+randnum.nextInt(100));	//1～100までのランダムを発生させる

			if(a!=0&&1<=ran&&ran<=a_prb){			//aが0でなくranがaの確率の範囲内
				act_no=LR_RUN;
			}
			else if(b!=0&&a_prb<ran&&ran<=b_prb){	//bが0でなくranがbの確率の範囲内
				if(STRESS>=10)STRESS-=10;
				else STRESS=0;
				act_no=STOP;
			}
			else if(c!=0&&b_prb<ran&&ran<=c_prb){		//cが0でなくranがcの確率の範囲内
				act_no=RL_RUN;
			}
			else if(d!=0&&c_prb<ran&&ran<=d_prb){		//dが0でなくranがdの確率の範囲内
				act_no=FLASH;
			}
			else if(e!=0&&d_prb<ran&&ran<=e_prb){		//eが0でなくranがeの確率の範囲内
				act_no=YAWN;
			}
			else if(f!=0&&e_prb<ran&&ran<=f_prb){		//fが0でなくranがfの確率の範囲内
				if(STRESS>=20)STRESS-=20;
				else STRESS=0;
				act_no=GROOMING;
			}
			else if(g!=0&&f_prb<ran&&ran<=g_prb){		//gが0でなくranがgの確率の範囲内
				if(STRESS>=100)STRESS-=100;
				else STRESS=0;
				act_no=SLEEP;
			}
			else{
				System.out.println("入力が間違っているか、乱数が間違っています");
			}
			return act_no;
		}

//-----------------------------------------------------
//障害物等の行動制御
	public void runAction(){
		if(ACT==LR_RUN){		//左→右走り
			if(ax>=X-gazouX){	//右端っこ
				ACT=STOP;		//止まる
				gazou=2;
			}
			else{
				ax=ax+xspd;				//+10づつ移動
				STRESS=STRESS+xspd;		//走ると疲労蓄積
			}
		}
		if(ACT==RL_RUN){		//右→左走り
			if(ax<=gazouX){		//左端っこ
				ACT=STOP;		//止まる
				gazou=2;
			}
			else{
				ax=ax-xspd;			//-10づつ移動
				STRESS=STRESS+xspd;	//走ると疲労蓄積
			}
		}
	}
/////////////////////////////////////////////////////////////////////////
//インナークラス
	class GameMouseAdapter extends MouseAdapter{
		public void mouseClicked(MouseEvent arg0){
			click=true;
			gazou=2;		//停止の画像
			paint();		//描画
			ACT=STOP;		//行動内容を停止

		}
	}
}

