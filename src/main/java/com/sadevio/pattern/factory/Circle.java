package com.sadevio.pattern.factory;

/**
 * Concrete shape used by the Factory pattern example.
 */
public class Circle implements Shape {

	   @Override
	   public void draw() {
	      System.out.println("Inside Circle::draw() method.");
	   }
	}
