package mogura;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;
import javax.swing.JFrame;

/**
 *	モグラと四角い背景を表示。
 *	モグラがスレッドで移動する。
 *
 */
public class Mogura extends JFrame {

	/** シリアライズID */
	private static final long serialVersionUID = 1L;

	/** 画像を格納するバッファ */
	private BufferedImage moguraImage;

	/** 画像を描画するクラス */
	public AnimatedCanvas animatedCanvas;

	/**
	 * コンストラクター
	 * JFrameの設定を行う
	 */
	public Mogura(){
		try {
			//画像の読み込み
			URL url = new URL("http://msyk.net/keio/JavaBook/eclipse-indigo/mogura.gif");
			moguraImage = ImageIO.read(url);
		} catch (IOException e){
			throw new RuntimeException(e);
		}

		//「×」ボタンを押した時Frameを終了させる
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		//レイアウトマネージャを無効
		this.getContentPane().setLayout(null);

		//レイアウトにAnimatedCanvasクラス（Canvas継承）を追加
		this.getContentPane().add(new AnimatedCanvas(moguraImage));

		//コンポーネントの大きさを設定
		this.setBounds(0,0,400,400);

		//フレームを表示
		this.setVisible(true);
	}

	public static void main(String[] args) {
		new Mogura();
	}
}

/**
 *
 *	キャンバスの基本設定
 *
 */
class ImageCanvas extends Canvas{
	/** シリアライズID */
	private static final long serialVersionUID = 1L;

	/** 画像データ */
	protected Image presenImage;

	/** 画像の横幅と縦 */
	protected int width , height;

	/** 画像のx座標、y座標 */
	protected int x_position =0;
	protected int y_position =0;

	/**
	 * コンストラクター
	 * @param img
	 */
	public ImageCanvas(Image img) {

		//画像データ
		presenImage = img;

		//画像データの横幅を取得
		width = presenImage.getWidth(this);

		//画像データの縦幅を取得
		height = presenImage.getHeight(this);

		//キャンバスのサイズを画像データに合わせる
		setSize(width, height);
	}
}

/**
 *
 * スレッドを使用してのモグラの描画
 *
 */
class AnimatedCanvas extends ImageCanvas implements Runnable{

	/** シリアライズID */
	private static final long serialVersionUID = 1L;

	/** 変化させるモグラのy座標 */
	private int y_position;

	/**
	 * コンストラクター
	 * @param img
	 */
	public AnimatedCanvas(Image img) {
		super(img);		//親クラスに画像を送る
		Thread myTh = new Thread(this);
		myTh.start();
	}

	public void run(){

		//y座標が画像の縦幅分上に行くまで
		while(y_position > -height){
			try {
				Thread.sleep(1000);
			}
			catch(Exception e) {
				System.out.println(e.getMessage());
			}
			System.out.println("y_position="+y_position);
			y_position = y_position -10;

			//再描画
			repaint();
		}

	}

	@Override
	public void paint (Graphics cg) {
		//カラーの設定
		cg.setColor(Color.GREEN);

		//四角の描画
		cg.fillRect(0, 0, width, height);

		//モグラの描画
		cg.drawImage(presenImage,  x_position, y_position, this);
	}
}