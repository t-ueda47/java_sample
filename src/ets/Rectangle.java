/**
 * 結城ひろしの教科書
 *
 *
 */


package ets;

public class Rectangle {

	final int INITIAL_WIDTH=40;
	final int INITIAL_HEIGHT=40;
	int width;
	int height;
	int x,y;

	Rectangle(){
		width=INITIAL_WIDTH;
		height=INITIAL_HEIGHT;
		this.x=0;
		this.y=0;

	}

	Rectangle(int width,int height){
		this.width=width;
		this.height=height;
	}


	Rectangle(int width,int height,int x,int y){
		this.width=width;
		this.height=height;
		this.x=x;
		this.y=y;
	}

	void setLocatin(int x,int y){
		this.x=x;
		this.y=y;
	}

	void setSize(int w,int h){
		this.width=w;
		this.height=h;
	}

	public String toString(){
		String s="["+x+","+y+","+width+","+height+"]";
		System.out.println(s);
		return s;
	}

	int getArea(){
		return width*height;
	}

//-----------------------------------------------------------------
	Rectangle intersect(Rectangle r){

		Rectangle rectA=new Rectangle(120,40,30,50);

		//rectA
		int ax=rectA.x;
		int ay=rectA.y;
		int w1=rectA.width;
		int h1=rectA.height;

		//rectB
		int bx=r.x;
		int by=r.y;
		int w2=r.width;
		int h2=r.height;

		//rectC
		int cx,cy,dx,dy;//重なった場合の四角の左上右下xy

		boolean kasanari;

		Rectangle rectC;

		if(-w2<(bx-ax)&&(bx-ax)<w1){
			if(-h2<(by-ay)&&(by-ay)<h1){
				kasanari=true;
			}else{
				kasanari=false;
			}
		}else{
			kasanari=false;
		}
		//System.out.println(kasanari);

		if(kasanari){
			cx=Math.max(ax, bx);
			cy=Math.max(ay, by);
			dx=Math.min(ax+w1, bx+w2);
			dy=Math.min(ay+h1, by+h2);

			rectC=new Rectangle(cx,cy,dx-cx,dy-cy);
		}
		else{
			rectC=null;
		}

		return rectC;	//Rectクラスの参照を返す
	}
//-----------------------------------------------------------------
	public static void main(String[] args) {

		Rectangle rectA=(new Rectangle(100,45,1000,50));

		Rectangle rectC=rectA.intersect(rectA);
		if(rectC==null){
			System.out.println("null");
		}else{
			(rectA.intersect(rectA)).toString();
		}

	}
}
