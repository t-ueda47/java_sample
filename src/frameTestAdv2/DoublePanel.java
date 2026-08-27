package frameTestAdv2;

import java.awt.*;
import javax.swing.*;
public class DoublePanel extends JFrame{

	JPanel pnl[]=new JPanel[2];	//パネルを２つ用意

	DoublePanel(){
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		setLayout(new BorderLayout());	//
		pnl[0]=new JPanel(new GridLayout(1,3));	//１行３列のグリッド
		for(int i=0;i<3;i++){
			pnl[0].add(new Checkbox("check"+i));
		}
		pnl[1]=new JPanel(new GridLayout(2,5));	//２行５列のグリッド
		for(int i=0;i<10;i++){
			pnl[1].add(new JButton("Button"+i));
		}
		add(pnl[0],BorderLayout.NORTH);
		add(pnl[1],BorderLayout.CENTER);
		setSize(400,400);
		setVisible(true);
	}

	public static void main(String[] args) {
		new DoublePanel();
	}
}
