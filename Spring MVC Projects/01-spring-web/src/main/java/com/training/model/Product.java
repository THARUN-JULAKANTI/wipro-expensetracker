package com.training.model;

public class Product {
int id;
String name;
double price;
public Product(int id, String name, double price) {
	super();
	this.id = id;
	this.name = name;
	this.price = price;
}
public Product() {
	super();
	
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public double getPrice() {
	return price;
}
public void setPrice(double price) {
	this.price = price;
}
public double getDiscount() {
	return this.price*0.10;
}
public double getNetPrice() {
	return this.price-this.getDiscount();
}
@Override
public String toString() {
	return "Product [id=" + id + ", name=" + name + ", price=" + price + "]";
}



}
