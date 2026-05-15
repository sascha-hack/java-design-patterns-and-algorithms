package com.sadevio.pattern.factory;

/**
 * Concrete square used by the Factory pattern example.
 */
public class Square implements Shape {

   @Override
   public void draw() {
      System.out.println("Inside Square::draw() method.");
   }
}
