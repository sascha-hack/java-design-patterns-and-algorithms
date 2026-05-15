package com.sadevio.patterns.proxy;

/**
 * Lazy-loading proxy that creates a {@link RealImage} only when display is requested.
 */
public class ProxyImage implements Image{

   private RealImage realImage;
   private String fileName;

   /**
    * Creates a proxy for an image file.
    *
    * @param fileName image file name
    */
   public ProxyImage(String fileName){
      this.fileName = fileName;
   }

   @Override
   public void display() {
      if(realImage == null){
         realImage = new RealImage(fileName);
      }
      realImage.display();
   }
}
