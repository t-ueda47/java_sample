package moguraNew2;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JFrame;

/**
 *
 * モグラのアニメーションと
 * マウスの受付
 *
 */
public class Mogura2 extends JFrame implements  MouseListener {

	/** シリアライズID */
	private static final long serialVersionUID = 1L;

	/** 画像を格納するバッファ */
	private BufferedImage moguraImage;

	public Mogura2() {
		try {
			moguraImage = ImageIO.read(this.getClass().getResource("unnamed.png"));
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
		//「×」ボタンを押した時Frameを終了させる
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		// レイアウトの設定
		this.getContentPane().setLayout(null);    //この行を追加

		//レイアウトにImageCanvasクラス（Canvas継承）を追加
		this.getContentPane().add(new AnimatedCanvas(moguraImage));	//この行を変更

		//コンポーネントの大きさを設定
		this.setBounds(0 ,0, 400, 400);

		//フレームを表示
		this.setVisible(true);

		this.addMouseListener(this);		//マウス操作を受け付ける
	}

	public static void main(String[] args) {
		new Mogura2();
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		System.out.println("クリック");
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO 自動生成されたメソッド・スタブ

	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO 自動生成されたメソッド・スタブ

	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO 自動生成されたメソッド・スタブ

	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO 自動生成されたメソッド・スタブ

	}
}

/**
 *
 * モグラの画像そのものを描画するクラス
 *
 */
class ImageCanvas extends Canvas{

	/** シリアライズID */
	private static final long serialVersionUID = 1L;

	/** モグラ画像 */
	Image presenImage;

	/** モグラ画像の横幅、縦幅 */
	int width, height;


	/**
	 * コンストラクター
	 */
	public ImageCanvas(Image img) {
		presenImage = img;
		width = presenImage.getWidth(this);
		height = presenImage.getHeight(this);
		this.setSize(width, height);
	}
	public void paint(Graphics g) {
		g.drawImage(presenImage, 0, 0, this);
	}
}

/**
 *
 * モグラのアニメーション
 *
 */
class AnimatedCanvas extends ImageCanvas implements Runnable{

	/** シリアライズID */
	private static final long serialVersionUID = 1L;
	Thread myTh;
	Color backColor = Color.pink;
	float visibleArea;

	public AnimatedCanvas(Image img)  {
		super(img);

		myTh = new Thread(this);
		myTh.start();
	}

	public void run() {
		//Graphics cg = this.getGraphics();
		//cg.setColor(backColor);
		for(visibleArea = 0; visibleArea <= 1.0; visibleArea += 0.1)  {
			//cg.fillRect(0,0,width,height);
//			cg.drawImage(presenImage, 0, (int)(height*(1-visibleArea)), this);
			try  {
				Thread.sleep(1000);
			}
			catch(Exception e)  {
				System.out.println(e.getMessage());
			}
			System.out.println("visibleArea ="+visibleArea );
			//再描画
			repaint();

		}
		this.getParent().remove(this);	//この行を追加する
	}
	public void paint(Graphics g) {
		g.setColor(backColor);
		g.fillRect(0,0,width,height);
		g.drawImage(presenImage, 0, (int)(height*(1-visibleArea)), this);
	}

}



