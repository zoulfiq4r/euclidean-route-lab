package m1TSP2026;

import java.util.Random;
import java.util.Objects;

// sz means square size and is 100 by default
public class PlanePosition {
  public static final int sz = 100;
  private int x;
  private int y;

  // create a position freely with x and y as parameters
  public PlanePosition(int x, int y) {
    this.x = x;
    this.y = y;
  }

  // create a position randomly within a square of size sz 0 ≤ x < squareSize and 0 ≤ y < squareSize ( c2)
  public PlanePosition(int sz) {
    Random randomnumber = new Random();
    this.x = randomnumber.nextInt(sz);
    this.y = randomnumber.nextInt(sz);
  }

  public PlanePosition() {
   this(sz);
  }

  public int getX(){
    return this.x;
  }
  public int getY(){
  return this.y;
  }

   // red = real ecludion distance
  public double distanceWith(PlanePosition p) {
      double red = distanceIntSqWith(p) ;
     return Math.sqrt(red);
    }

   // hd = horizontal diff and vd = vertical difference and ssl= sqaured straight-line
  public int distanceIntSqWith(PlanePosition p){
      int hd = p.getX() - this.x;
      int vd = p.getY() - this.y;
      int ssl = hd*hd + vd*vd ;
      return ssl ;
    }

    @Override 
  public String toString() {
      return "(" + this.x + "," + this.y + ")";
    }
      //they are equal if they have the same coordinates
    @Override
  public boolean equals(Object obj) {
   if ( this == obj )
    {
       return true;
    }
   if (!(obj instanceof PlanePosition))
    {
       return false ;
    }
    PlanePosition other = (PlanePosition) obj;
    return this.x == other.x && this.y== other.y;
    }

  @Override
  public int hashCode() {
      return Objects.hash(x, y);
  }

}
