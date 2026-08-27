package frameTestAdv3;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class TestImage extends JLabel{
	BufferedImage bg;

	TestImage(){

		//画像の読み込み
		try {
			bg=ImageIO.read(this.getClass().getResource("images/DUKE.GIF"));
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
		g.drawImage(bg,5,5,this);
		//g.dispose();
	}
}
