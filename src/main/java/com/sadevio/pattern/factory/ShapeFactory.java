package com.sadevio.pattern.factory;

/**
 * Factory that creates {@link Shape} implementations from simple type names.
 */
public class ShapeFactory {
	
   /**
    * Creates a shape matching the supplied type.
    *
    * @param shapeType supported values are {@code CIRCLE}, {@code RECTANGLE}, and {@code SQUARE}
    * @return matching shape, or {@code null} when the type is unknown
    */
   public Shape getShape(String shapeType){
     
	  if(shapeType == null){
         return null;
      }	
	  
      if(shapeType.equalsIgnoreCase("CIRCLE")){
         return new Circle();
         
      } else if(shapeType.equalsIgnoreCase("RECTANGLE")){
         return new Rectangle();
         
      } else if(shapeType.equalsIgnoreCase("SQUARE")){
         return new Square();
      }
      
      return null;
   }
}
