package com.sadevio.patterns.proxy;

/**
 * Real image object that simulates loading an image from disk.
 */
public class RealImage implements Image {

   private String fileName;

   /**
    * Loads the image represented by the supplied file name.
    *
    * @param fileName image file name
    */
   public RealImage(String fileName){
      this.fileName = fileName;
      loadFromDisk(fileName);
   }

   @Override
   public void display() {
      System.out.println("Displaying " + fileName);
   }

   private void loadFromDisk(String fileName){
      System.out.println("Loading " + fileName);
   }
}
