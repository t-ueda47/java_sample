package frameTestAdv;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;
public class Image  extends JPanel{

	BufferedImage bg;
	Graphics g;
	Font font;
	String str;

	Image(){

		ReadMessage.readmess();	//ファイル読み込みのメソッド
		//フォントの設定
		font=new Font("Serif",Font.PLAIN,24);
		//画像の読み込み
		try {
			bg=ImageIO.read(this.getClass().getResource("images/back.png"));
			Dimension d=new Dimension(bg.getWidth(),bg.getHeight());
			setPreferredSize(d);

		} catch (IllegalArgumentException e) {
			JOptionPane.showMessageDialog(null,"ファイルが読み込めません",
					"イメージビュー",JOptionPane.ERROR_MESSAGE);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void paintComponent(Graphics g){
		str=ReadMessage.data.get(0);
		g.drawImage(bg,5,5,this);
		g.setColor(Color.BLACK);
		g.drawString(str,10,60);
		g.setColor(Color.RED);
		g.setFont(font);
		g.drawString("出来たかな？",80,90);
		g.dispose();
	}

}

