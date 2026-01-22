package com.training;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.training.config.MyConfiguration1;
import com.training.model.HelloWorld;
import com.training.model.Person;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	  ApplicationContext context;
          context=new AnnotationConfigApplicationContext(MyConfiguration1.class);
      //   Shape shape;
       //  shape=(Shape) context.getBean("circleBean");
      //   System.out.println(shape.getArea());
        // shape=(Shape) context.getBean("squareBean");
         //System.out.println(shape.getArea());
         //Person person;
        // person=(Person) context.getBean("personBean");
         //System.out.println(person);
       //  Customer customer=(Customer) context.getBean("customerBean");
         //	System.out.println(customer);
          //Loan loan=(Loan) context.getBean("loanBean");
          //System.out.println(loan);
   HelloWorld helloWorld=(HelloWorld) context.getBean("hw");
   System.out.println(helloWorld);
   Person person=(Person) context.getBean("personBean");
   System.out.println(person);
    }
}
