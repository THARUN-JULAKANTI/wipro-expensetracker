package com.training.model;

public class Circle implements Shape {
int radius ;

@Override
public void setSize(int size) {
	// TODO Auto-generated method stub
	this.radius=size;
}

@Override
public double getArea() {
	// TODO Auto-generated method stub
	return 3.14*this.radius*this.radius;
}


}
