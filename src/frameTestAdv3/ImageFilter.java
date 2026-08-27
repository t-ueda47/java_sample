package frameTestAdv3;

import java.io.File;

import javax.swing.filechooser.FileFilter;

public class ImageFilter extends FileFilter implements java.io.FileFilter{

	boolean dircheck;

	ImageFilter(){
		this.dircheck=true;
	}
	ImageFilter(boolean dircheck){
		this.dircheck=dircheck;
	}

	@Override
	public boolean accept(File f) {
		if(f!=null){
			if(f.isDirectory()==true)return dircheck;
			String ext=f.getName().toLowerCase();

			if(ext.endsWith(".png")==true||
			ext.endsWith(".jpeg")==true ||
			ext.endsWith(".bmp")==true ||
			ext.endsWith(".jpg")==true ||
			ext.endsWith(".gif")==true)
			return true;

		}

		return false;
	}

	@Override
	public String getDescription() {
		return "‰æ‘œƒtƒ@ƒCƒ‹(jpg,jpeg,png,gif,bmp)";
	}

}
