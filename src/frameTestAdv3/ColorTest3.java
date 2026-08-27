package frameTestAdv3;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class ColorTest3 extends JFrame{

	ColorTest3(){
		setSize(640, 450);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		PanelTest panel = new PanelTest();
		PanelTest2 panel2 = new PanelTest2();

		//コンポーネントの幅と高さを設定
		panel.setPreferredSize(new Dimension(200, 200));
		panel2.setPreferredSize(new Dimension(200, 200));

		setLayout(new BorderLayout());	//
		add(panel,BorderLayout.NORTH);
		add(panel2,BorderLayout.SOUTH);

		setVisible(true);
		setLocationRelativeTo(null);

	}

	public static void main(String[] args) {
		new ColorTest3();
	}

}
///////////////////////////////////////////////////
//extendsするのはJLabelでも可
class PanelTest extends JPanel {

	int LENGTH=200;
	float red, green, blue;

	public PanelTest() {
  	setBackground(Color.white);
  }

//-------------------------------------------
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


//--------------------------------------------------------------
//extendsするのはJLabelでも可
class PanelTest2 extends JPanel {

	int LENGTH=200;
    float red, green, blue;

	public PanelTest2() {
    	setBackground(Color.red);
    }

    public void paintComponent(Graphics g) {

	// ウィンドウ内に描画したい図形をここに書く
    	for (int i=0; i<LENGTH; i++) {
    		red = 1.0F-(float)i/ (float)LENGTH;
    		green = 0.0F;
    		blue = (float)i / (float)LENGTH;
            g.setColor(new Color(red, green, blue));
            g.drawLine(0, i, LENGTH, i);
    	}
    }
}




