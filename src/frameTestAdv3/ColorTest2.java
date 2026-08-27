package frameTestAdv3;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class ColorTest2 extends JFrame{

	ColorTest2(){
		setSize(640, 480);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		MyPanel2 panel = new MyPanel2();
		add(panel);
		setVisible(true);
	}

	public static void main(String[] args) {
		new ColorTest2();
	}

}
//extendsするのはJLabelでも可
class MyPanel2 extends JPanel {

	int LENGTH=200;
    float red, green, blue;

	public MyPanel2() {
    	setBackground(Color.white);
    }

    public void paintComponent(Graphics g) {

	// ウィンドウ内に描画したい図形をここに書く
    	for (int i=0; i<LENGTH; i++) {
    		red = (float)i/ (float)LENGTH;
    		green = 0.0F;
    		blue = 1.0F - (float)i / (float)LENGTH;
            g.setColor(new Color(red, green, blue));
            g.drawLine(0, i, LENGTH, i);
    	}
    }
}




