package com.sadevio.patterns.prototype;

/**
 * Prototype shape representing a square.
 */
public class Square extends Shape {

	   public Square(){
	     type = "Square";
	   }

	   @Override
	   public void draw() {
	      System.out.println("Inside Square::draw() method.");
	   }
	}
