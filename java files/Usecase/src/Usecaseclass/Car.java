package Usecaseclass;

public class Car {
	  String brand;
	    String model;
	    String color;
	    Car(){
	    	brand="suzuki";
	    	model=null;
	    	color="red";
	    }

	    // Parameterized Constructor
	    Car(String brand, String model, String color) {
	        this.brand = brand;
	        this.model = model;
	        this.color = color;

}
}