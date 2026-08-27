package design_pattern;

/**
 * Abstract Class(アブストラクト・クラス)パターンのお話をします。 これは非常に基本的なパターンであり、
 *  一言で言えば「抽象クラスって何のためにあるの？」という問いに答えるパターンです。
 *  共通なメソッド群を抽象メソッドとして宣言します。 MusicPlayerとVideoPlayerは共通の親クラス
 *  (基底クラス、スーパークラス)として、 Playerクラスを持つことにします(extends Playerの部分に注目)。
 *
 */

public class AbstractPattern {

	static abstract class Player {
		/**	タイトルのロード	*/
	    public abstract void load(String title);
		/**	画像or音楽のプレイ	*/
	    public abstract void play();
		/**	画像or音楽のポーズ	*/
	    public abstract void pause();
		/**	画像or音楽のストップ	*/
	    public abstract void stop();
	}

	/**
	 * 音楽のロード/プレイなどをコントロールするクラス
	 *
	 */
	static class MusicPlayer extends Player {
	    public void load(String title){
	    	System.out.println(title+"の曲をロードします");
	    }
	    public void play() {
	    	System.out.println("曲を流します");
	    }
	    public void pause() {
	    	System.out.println("曲をポーズします");
	    }
	    public void stop() {
	    	System.out.println("曲を停止します");
	    }
	}


	/**
	 * 映像のロード/プレイなどをコントロールするクラス
	 *
	 */
	static class VideoPlayer extends Player {
	    public void load(String title) {
	    	System.out.println(title+"の映像をロードします");
	    }
	    public void play() {
	    	System.out.println("映像を流します");
	    }
	    public void pause() {
	    	System.out.println("映像をポーズします");
	    }
	    public void stop() {
	    	System.out.println("映像を停止します");
	    }
	}

	/**
	 * ここでは、MusicPlayerのインスタンスmplayとVideoPlayerのインスタンスvplayをあわせて、
	 * 1つのPlayerの配列に押し込んでいます。 そしてforループで回してstopメソッドを呼び出しています。
	 * この部分、player[i]に格納されているのがどのクラスのインスタンスなのかを
	 * 調べていないことに注目してください。 これは、ポリモルフィズムの典型的な例です。
	 * これができるのは、Playerという共通の親クラスがあるからです。
	 * Abstract Classパターンを使わないと、MusicPlayerとVideoPlayerはばらばらでした。
	 * でも、Playerという抽象クラス(abstract class)を導入することで、
	 * ばらばらだったMusicPlayerとVideoPlayerがまとまり、 1つの「型(type)」を作ったことになるのです。
	 */
	public static void main(String[] args) {
		Player mplay = new MusicPlayer();
        mplay.load("bach.mid");
        mplay.play();

        Player vplay = new VideoPlayer();
        vplay.load("mi2.avi");
        vplay.play();

        Player[] player = { mplay, vplay };
        for (int i = 0; i < player.length; i++) {
            player[i].stop();
        }
	}

}
