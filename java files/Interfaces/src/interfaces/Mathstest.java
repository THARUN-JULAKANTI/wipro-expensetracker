package interfaces;

public class Mathstest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Maths m = (a,b)->a+b;
		Area a = radius -> 3.14*radius*radius;
		System.out.println("Addition: " + m.add(100, 260));
		System.out.println("Circle Area: " + a.calCircleArea(5));
	
	}

}
