package frameTestAdv3;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class ImageView2D extends JLabel{
	private static final long serialVersionUID = 1L;
	BufferedImage bgimage;
	ImageView2D(){
	}

	ImageView2D(String fname){
		try {
			//bimage=ImageIO.read(this.getClass().getResource("images/BACK.GIF"));
			bgimage=ImageIO.read(new File(fname));
			Dimension d=new Dimension(bgimage.getWidth(),bgimage.getHeight());
			setPreferredSize(d);
		} catch (IOException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null,"ファイルが読み込めません",
					"イメージビュー",JOptionPane.ERROR_MESSAGE);
		}
	}

	void openFile(File f){
		try {
			bgimage=ImageIO.read(f);
			Dimension d=new Dimension(bgimage.getWidth(),bgimage.getHeight());
			setPreferredSize(d);
		} catch (IOException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null,"ファイルが読み込めません",
					"イメージビュー",JOptionPane.ERROR_MESSAGE);
		}
	}
	protected void paintComponent(Graphics g){
		g.drawImage(bgimage,0,0,this);
	}
}




