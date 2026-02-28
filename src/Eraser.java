import java.awt.Point;
import java.awt.Polygon;
import java.util.LinkedList;

public class Eraser {
 private int size;
 private Point position;

 public Eraser(int size) {
  this.size = size;
  this.position = new Point(0, 0);
 }

 public void setPosition(Point position) {
  this.position = position;
 }

 public void eraseShapes(LinkedList<Shape> shapes) {
  shapes.removeIf(shape -> isPointNear(position, shape));
 }

 private boolean isPointNear(Point point, Shape shape) {
  switch (shape.getType()) {
   case "point":
    return point.distance(shape.getStart()) <= size;
   case "line":
    return pointToLineDistance(point, shape.getStart(), shape.getEnd()) <= size;
   case "circle":
   case "filled_circle":
    int radius = shape.getRadius();
    return point.distance(shape.getStart()) <= (radius + size);
   case "square":
   case "filled_square":
    return isPointInsideSquare(point, shape);
   case "star":
    return isPointInStar(point, shape.getStart(), shape.getEnd(), size);
   default:
    return false;
  }
 }

 private double pointToLineDistance(Point p, Point start, Point end) {
  double lineLength = start.distance(end);
  if (lineLength == 0) return p.distance(start);
  double t = ((p.x - start.x) * (end.x - start.x) + (p.y - start.y) * (end.y - start.y)) / Math.pow(lineLength, 2);
  t = Math.max(0, Math.min(1, t));
  Point closestPoint = new Point((int) (start.x + t * (end.x - start.x)), (int) (start.y + t * (end.y - start.y)));
  return p.distance(closestPoint);
 }

 private boolean isPointInsideSquare(Point p, Shape shape) {
  int minX = Math.min(shape.getStart().x, shape.getEnd().x);
  int minY = Math.min(shape.getStart().y, shape.getEnd().y);
  int maxX = Math.max(shape.getStart().x, shape.getEnd().x);
  int maxY = Math.max(shape.getStart().y, shape.getEnd().y);
  return (p.x >= minX - size && p.x <= maxX + size) && (p.y >= minY - size && p.y <= maxY + size);
 }

 private boolean isPointInStar(Point p, Point start, Point end, int eraseSize) {
  double radius = start.distance(end) / 2;
  double angle = Math.PI / 5;
  double outerRadius = radius;
  double innerRadius = radius / 2.5;
  int[] xPoints = new int[10];
  int[] yPoints = new int[10];
  for (int i = 0; i < 10; i++) {
   double currentRadius = (i % 2 == 0) ? outerRadius : innerRadius;
   double x = start.x + currentRadius * Math.cos(angle * i);
   double y = start.y + currentRadius * Math.sin(angle * i);
   xPoints[i] = (int) x;
   yPoints[i] = (int) y;
  }
  Polygon starPolygon = new Polygon(xPoints, yPoints, 10);
  return starPolygon.contains(p.x, p.y) || p.distance(start) <= outerRadius + eraseSize;
 }
}
