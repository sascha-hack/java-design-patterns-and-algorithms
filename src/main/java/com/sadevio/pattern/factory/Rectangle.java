package com.sadevio.pattern.factory;

/**
 * Concrete rectangle used by the Factory pattern example.
 */
public class Rectangle implements Shape {

   @Override
   public void draw() {
      System.out.println("Inside Rectangle::draw() method.");
   }
   
}
