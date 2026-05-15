package com.sadevio.patterns.prototype;

import java.util.Hashtable;

/**
 * In-memory registry that stores and clones shape prototypes.
 */
public class ShapeCache {
	
   private static Hashtable<String, Shape> shapeMap 
      = new Hashtable<String, Shape>();

   /**
    * Returns a clone of a cached shape.
    *
    * @param shapeId identifier of the cached prototype
    * @return cloned shape instance
    */
   public static Shape getShape(String shapeId) {
      Shape cachedShape = shapeMap.get(shapeId);
      return (Shape) cachedShape.clone();
   }

   /**
    * Loads sample prototypes into the cache.
    */
   public static void loadCache() {
      Circle circle = new Circle();
      circle.setId("1");
      shapeMap.put(circle.getId(),circle);

      Square square = new Square();
      square.setId("2");
      shapeMap.put(square.getId(),square);

      Rectangle rectangle = new Rectangle();
      rectangle.setId("3");
      shapeMap.put(rectangle.getId(),rectangle);
   }
}
