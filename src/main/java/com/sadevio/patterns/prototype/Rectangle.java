package com.sadevio.patterns.prototype;

/**
 * Prototype shape representing a rectangle.
 */
public class Rectangle extends Shape {

	   public Rectangle(){
	     type = "Rectangle";
	   }

	   @Override
	   public void draw() {
	      System.out.println("Inside Rectangle::draw() method.");
	   }
	}
