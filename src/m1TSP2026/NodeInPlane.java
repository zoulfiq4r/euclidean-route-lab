package m1TSP2026;
import m1graphs2026.Node;
import java.util.Objects;
import m1graphs2026.Graph;

public class NodeInPlane extends Node{
  private PlanePosition pos;


 public NodeInPlane (int id, Graph graphHolder) {
  super(id, graphHolder);
  this.pos= new PlanePosition();
 }

 public NodeInPlane (int id, String name, Graph graphHolder, int x, int y) {
  super(id, name, graphHolder);
  this.pos = new PlanePosition(x,y);
 }

 public NodeInPlane (int id, Graph graphHolder, PlanePosition pos) {
  super(id, graphHolder );
  this.pos = pos;
 }

 
  public NodeInPlane (int id, String name, Graph graphHolder) {
  super(id, name, graphHolder);
  this.pos = new PlanePosition();
 }
 public NodeInPlane (int id, Graph graphHolder, int x, int y) {
  super(id, graphHolder);
  this.pos = new PlanePosition(x, y);
 }
  public NodeInPlane(int id, Graph graphHolder, int squareSize) {
  super(id, graphHolder);
  this.pos = new PlanePosition(squareSize);
 }
public NodeInPlane(int id, String name , Graph graphHolder, int squareSize) {
  super(id,name , graphHolder);
  this.pos = new PlanePosition(squareSize);
 }
 public NodeInPlane(int id, String name , Graph graphHolder, PlanePosition pos) {
  super(id, name, graphHolder);
  this.pos = pos;
 }

  public PlanePosition getPosition(){
  return this.pos;
  }

  public double distanceWith(NodeInPlane o){
  return this.pos.distanceWith(o.getPosition());
  }
  public int  distanceIntSqWith(NodeInPlane o){
  return this.pos.distanceIntSqWith(o.getPosition());
  }

      @Override
  public boolean equals(Object obj) {
   if ( this == obj )
    {
       return true;
    }
   if (!(obj instanceof NodeInPlane))
    {
       return false ;
    }
    NodeInPlane other = (NodeInPlane) obj;
    return this.pos.equals(other.pos);
    }

  @Override
  public int hashCode() {
      return Objects.hash(pos);
  }
}

