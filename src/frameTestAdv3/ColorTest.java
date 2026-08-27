package frameTestAdv3;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JFrame;
import javax.swing.JPanel;

//public class ColorTest extends JFrame{
public class ColorTest{
	/*
	ColorTest(){
		setTitle("Basic Shapes");
		setSize(640, 480);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		MyPanel panel = new MyPanel();
		add(panel);
		setVisible(true);
	}*/

	public static void main(String[] args) {
		//new ColorTest();
		JFrame frame = new JFrame();
		frame.setTitle("Basic Shapes");
		frame.setSize(640, 480);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		MyPanel panel = new MyPanel();
		frame.add(panel);
		frame.setVisible(true);
	}
}
//extendsするのはJLabelでも可
class MyPanel extends JPanel {

	public MyPanel() {
    	//setBackground(Color.white);
    }
	@Override
    public void paintComponent(Graphics g) {
	// ウィンドウ内に描画したい図形をここに書く
	g.setColor(Color.red);
	g.fillRect(50,100,100,100);
	g.drawRect(200,100,100,100);

	g.setColor(Color.black);
	g.drawLine(350,100,450,200);

	g.setColor(Color.gray);
	g.fillOval(50,240,100,100);
	g.drawOval(200,240,100,100);

	g.setColor(Color.black);
	g.drawString("Welcome to java graphics.", 10, 20);
    }
}




