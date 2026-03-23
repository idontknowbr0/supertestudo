package game;

/*
CLASS: Point
DESCRIPTION: Ah, if only real-life classes were this straight-forward. We'll
             use 'Point' throughout the program to store and access 
             coordinates.
*/

public class Point implements Cloneable {
  public double x,y;

  /**
     * Constructs a Point at the given coordinates.
     *
     * @param inX the x coordinate
     * @param inY the y coordinate
     */
  public Point(double inX, double inY) { x = inX; y = inY; }
  
   /** @return the x coordinate */
  public double getX(){ return x;}

  /** @return the y coordinate */
  public double getY(){ return y;}

  /** @param x the new x coordinate */
  public void setX(double x){ this.x = x;}

  /** @param y the new y coordinate */
  public void setY(double y){ this.y = y;}
  
  /**
   * Returns a deep copy of this Point.
   * @return a new Point with the same coordinates
   */
  @Override
  public Point clone() {
	  return new Point(x, y);
  }
}