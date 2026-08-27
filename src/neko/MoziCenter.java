package neko;

public class MoziCenter {

	int width;				//描画エリアの幅
	int font_width;			//フォントの大きさ
	int font_number;		//フォントの数
	boolean even_number;	//偶数か否か
	boolean debug=false;


	MoziCenter(int width,int font_width){
		this.width=width;
		this.font_width=font_width;
	}

	//---------------------------------------------------------------------------
	public int centering(int font_number){

		int center=width/2;		//センター位置の決定
		int first_x=center;		//最初の文字のx座標

		//文字数が偶数かどうかチェック
		if(font_number%2==0)even_number=true;
		else even_number=false;

		if(debug)System.out.println("幅"+width);
		if(debug)System.out.println("フォントの大きさ"+font_width);
		if(debug)System.out.println("フォント数"+font_number);
		if(debug)System.out.println("センター位置"+center);

		if(!even_number){				//文字数＝奇数
			first_x=center-font_width/2;
		}

		for(int a=1;a<=(font_number/2)&&first_x>font_width;a++){
			first_x-=font_width;
			if(debug)System.out.println("最初の文字のx座標"+first_x);
		}

		return first_x;
	}
}
////////////////////////////////////////////////////////////////////////////////
