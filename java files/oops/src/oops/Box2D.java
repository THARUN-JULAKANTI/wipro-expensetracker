package oops;

public class Box2D {
	int length;
	int width;
	
	Box2D() {
		length = 1;
		width = 2;
	}
	
	Box2D(int length, int width) {
		this.length = length;
		this.width = width;
	}

	public int area() {
		return length * width;
	}

}
