import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

public class Circle {
 private Point center;
 private Point edge;
 private Color color;
 private boolean filled;
 private double rotationAngle;
 private Point boundingBoxTopLeft;
 private Point boundingBoxBottomRight;
 private boolean selected;
 private String label;
 private int borderWidth;

 public Circle(Point center, Point edge, Color color) {
  this.center = center;
  this.edge = edge;
  this.color = color;
  this.filled = false;
  this.rotationAngle = 0;
  this.boundingBoxTopLeft = new Point(center.x - getRadius(), center.y - getRadius());
  this.boundingBoxBottomRight = new Point(center.x + getRadius(), center.y + getRadius());
  this.selected = false;
  this.label = "";
  this.borderWidth = 1;
 }

 public void draw(Graphics g) {
  g.setColor(color);
  if (filled) {
   fill(g);
  } else {
   g.drawOval(center.x - getRadius(), center.y - getRadius(), getDiameter(), getDiameter());
  }
  if (selected) {
   g.setColor(Color.BLUE);
   g.drawRect(boundingBoxTopLeft.x, boundingBoxTopLeft.y, getDiameter(), getDiameter());
  }
 }

 public Color getColor() {
  return color;
 }

 public void setColor(Color color) {
  this.color = color;
 }

 public Point getCenter() {
  return center;
 }

 public void setCenter(Point center) {
  this.center = center;
  updateBoundingBox();
 }

 public Point getEdge() {
  return edge;
 }

 public void setEdge(Point edge) {
  this.edge = edge;
 }

 public int getDiameter() {
  return (int) Math.sqrt(Math.pow(edge.x - center.x, 2) +
   Math.pow(edge.y - center.y, 2));
 }

 public int getRadius() {
  return getDiameter() / 2;
 }

 public boolean contains(Point p) {
  double distance = center.distance(p);
  return distance <= getRadius();
 }

 public void translate(int dx, int dy) {
  center.translate(dx, dy);
  edge.translate(dx, dy);
  updateBoundingBox();
 }

 public Circle clone() {
  return new Circle(new Point(center), new Point(edge), new Color(color.getRGB()));
 }

 public double circumference() {
  return Math.PI * getDiameter();
 }

 public double area() {
  double radius = getRadius();
  return Math.PI * radius * radius;
 }

 public String toString() {
  return "Circle [center=" + center + ", edge=" + edge + ", color=" + color + "]";
 }

 public boolean intersects(Circle other) {
  double distanceBetweenCenters = center.distance(other.center);
  double radiusSum = this.getRadius() + other.getRadius();
  return distanceBetweenCenters <= radiusSum;
 }

 public boolean isEqual(Circle other) {
  return center.equals(other.center) && edge.equals(other.edge) && color.equals(other.color);
 }

 public Point getMidpoint() {
  return new Point(center.x, center.y);
 }

 public void resize(double factor) {
  int newDiameter = (int) (getDiameter() * factor);
  int newRadius = newDiameter / 2;
  int newEdgeX = center.x + newRadius;
  int newEdgeY = center.y;
  edge = new Point(newEdgeX, newEdgeY);
  updateBoundingBox();
 }

 public double distanceFrom(Point p) {
  double distance = center.distance(p);
  return Math.max(0, distance - getRadius());
 }

 public String getPositionInfo() {
  return String.format("Center: (%d, %d), Edge: (%d, %d)", center.x, center.y, edge.x, edge.y);
 }

 public void rotate(Point pivot, double angle) {
  double radians = Math.toRadians(angle);
  int newCenterX = (int) (Math.cos(radians) * (center.x - pivot.x) - Math.sin(radians) * (center.y - pivot.y) + pivot.x);
  int newCenterY = (int) (Math.sin(radians) * (center.x - pivot.x) + Math.cos(radians) * (center.y - pivot.y) + pivot.y);
  center = new Point(newCenterX, newCenterY);
  updateBoundingBox();
 }

 public Circle getBoundingCircle() {
  return new Circle(center, new Point(center.x + getDiameter(), center.y), color);
 }

 public void fill(Graphics g) {
  int diameter = getDiameter();
  g.setColor(color);
  g.fillOval(center.x - diameter / 2, center.y - diameter / 2, diameter, diameter);
 }

 public boolean isPointOnEdge(Point p) {
  double distance = center.distance(p);
  return Math.abs(distance - getRadius()) < 1e-6;
 }

 public void changeColor(Color newColor) {
  this.color = newColor;
 }

 public double getSectorArea(double angle) {
  return (angle / 360) * area();
 }

 public void toggleFill() {
  this.filled = !this.filled;
 }

 public boolean isFilled() {
  return filled;
 }

 public String getColorInfo() {
  return String.format("Color: (R: %d, G: %d, B: %d)", color.getRed(), color.getGreen(), color.getBlue());
 }

 public void reflectHorizontally() {
  center.y = -center.y;
  edge.y = -edge.y;
  updateBoundingBox();
 }

 public void reflectVertically() {
  center.x = -center.x;
  edge.x = -edge.x;
  updateBoundingBox();
 }

 public boolean overlapsWith(Circle other) {
  return this.intersects(other) || other.contains(this.center);
 }

 public void setSelected(boolean selected) {
  this.selected = selected;
 }

 public boolean isSelected() {
  return selected;
 }

 public void setLabel(String label) {
  this.label = label;
 }

 public String getLabel() {
  return label;
 }

 public void setBorderWidth(int width) {
  this.borderWidth = width;
 }

 public int getBorderWidth() {
  return borderWidth;
 }

 public void updateBoundingBox() {
  boundingBoxTopLeft = new Point(center.x - getRadius(), center.y - getRadius());
  boundingBoxBottomRight = new Point(center.x + getRadius(), center.y + getRadius());
 }

 public Point getBoundingBoxTopLeft() {
  return boundingBoxTopLeft;
 }

 public Point getBoundingBoxBottomRight() {
  return boundingBoxBottomRight;
 }

 public void logInfo() {
  System.out.println(toString());
 }

 public void drawBoundingBox(Graphics g) {
  g.setColor(Color.RED);
  g.drawRect(boundingBoxTopLeft.x, boundingBoxTopLeft.y, getDiameter(), getDiameter());
 }

 public void drawLabel(Graphics g) {
  if (!label.isEmpty()) {
   g.setColor(Color.BLACK);
   g.drawString(label, center.x, center.y - getRadius() - 5);
  }
 }

 public double[] getBoundingBox() {
  return new double[]{boundingBoxTopLeft.x, boundingBoxTopLeft.y, boundingBoxBottomRight.x, boundingBoxBottomRight.y};
 }

 public void stretch(double factorX, double factorY) {
  int newDiameterX = (int) (getDiameter() * factorX);
  int newDiameterY = (int) (getDiameter() * factorY);
  edge.x = center.x + newDiameterX / 2;
  edge.y = center.y + newDiameterY / 2;
 }

 public void shrink(double factor) {
  int newDiameter = (int) (getDiameter() / factor);
  edge.x = center.x + newDiameter / 2;
  edge.y = center.y + newDiameter / 2;
 }

 public double calculateDistance(Circle other) {
  return center.distance(other.center);
 }

 public boolean isInsideBoundingBox(Point p) {
  return p.x >= boundingBoxTopLeft.x && p.x <= boundingBoxBottomRight.x &&
   p.y >= boundingBoxTopLeft.y && p.y <= boundingBoxBottomRight.y;
 }

 public boolean isCircleEqual(Circle other) {
  return this.isEqual(other) && this.getDiameter() == other.getDiameter();
 }

 public boolean intersectsBoundingBox(Circle other) {
  return isInsideBoundingBox(other.boundingBoxTopLeft) || isInsideBoundingBox(other.boundingBoxBottomRight);
 }

 public void mirror() {
  translate(-center.x * 2, -center.y * 2);
 }
}
