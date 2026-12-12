package OOPS;

interface Resizable{
	void resizewidth(int width);
	void resizeheight(int height);
}

class Rectangle implements Resizable{
	private int width;
	private int height;
	public Rectangle(int width, int height) {
		this.width=width;
		this.height=height;
	}
	@Override
	public void resizewidth(int newWidth) {
		width=newWidth;
	}
	@Override
	public void resizeheight(int newHeight) {
		height=newHeight;
	}
	public void displayDimension() {
		System.out.println("Width: "+width);
		System.out.println("Height: "+height);
	}
}

public class Exp5 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Rectangle rectangle= new Rectangle(5,7);
		System.out.println("Original Dimensions: ");
		rectangle.displayDimension();
		rectangle.resizewidth(8);
		rectangle.resizeheight(10);
		System.out.println("Resized Dimensions: ");
		rectangle.displayDimension();
	}
}
