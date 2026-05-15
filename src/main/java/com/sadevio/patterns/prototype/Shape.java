package com.sadevio.patterns.prototype;

/**
 * Base prototype class for cloneable shape examples.
 */
public abstract class Shape implements Cloneable {
	   
	   private String id;
	   protected String type;
	   
	   /**
	    * Draws the shape to standard output.
	    */
	   abstract void draw();
	   
	   /**
	    * @return human-readable shape type
	    */
	   public String getType(){
	      return type;
	   }
	   
	   /**
	    * @return cache identifier for this prototype
	    */
	   public String getId() {
	      return id;
	   }
	   
	   /**
	    * Assigns the cache identifier for this prototype.
	    *
	    * @param id cache identifier
	    */
	   public void setId(String id) {
	      this.id = id;
	   }
	   
	   /**
	    * Creates a shallow copy of this shape.
	    *
	    * @return cloned shape instance
	    */
	   public Object clone() {
	      Object clone = null;
	      try {
	         clone = super.clone();
	      } catch (CloneNotSupportedException e) {
	         e.printStackTrace();
	      }
	      return clone;
	   }
	}
