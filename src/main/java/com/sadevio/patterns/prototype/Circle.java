package com.sadevio.patterns.prototype;

/**
 * Prototype shape representing a circle.
 */
public class Circle extends Shape {

	   public Circle(){
	     type = "Circle";
	   }

	   @Override
	   public void draw() {
	      System.out.println("Inside Circle::draw() method.");
	   }
	}
