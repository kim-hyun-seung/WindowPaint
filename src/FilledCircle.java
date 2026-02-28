import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

public class FilledCircle extends Shape {
 private int radius;
 private boolean isSelected;
 private Point dragStartPoint;
 private String label;
 private boolean draggable;
 private float alpha;
 private int rotationAngle;

 public FilledCircle(Point center, int radius, Color color) {
  super("filled_circle", center, new Point(center.x + radius, center.y + radius), color);
  this.radius = radius;
  this.isSelected = false;
  this.dragStartPoint = null;
  this.label = "";
  this.draggable = true;
  this.alpha = 1.0f;
  this.rotationAngle = 0;
 }

 public int getRadius() {
  return radius;
 }

 public Point getCenter() {
  return getStart();
 }

 @Override
 public Color getColor() {
  return super.getColor();
 }

 public void draw(Graphics g) {
  g.setColor(getColor());
  int x = getCenter().x - radius;
  int y = getCenter().y - radius;
  g.fillOval(x, y, radius * 2, radius * 2);
  if (isSelected) {
   g.setColor(Color.BLACK);
   g.drawOval(x, y, radius * 2, radius * 2);
  }
  drawWithLabel(g);
 }

 @Override
 public String toString() {
  return "FilledCircle [Center=" + getCenter() + ", Radius=" + radius + ", Color=" + getColor() + "]";
 }

 public boolean intersects(Point p) {
  double distance = p.distance(getCenter());
  return distance <= radius;
 }

 public boolean intersects(FilledCircle other) {
  double distance = this.getCenter().distance(other.getCenter());
  return distance <= (this.radius + other.radius);
 }

 public void resize(int newRadius) {
  this.radius = newRadius;
 }

 public void move(Point newCenter) {
  setStart(newCenter);
  setEnd(new Point(newCenter.x + radius, newCenter.y + radius));
 }

 public FilledCircle copy() {
  return new FilledCircle(getCenter(), radius, getColor());
 }

 public Object[] toArray() {
  return new Object[]{getCenter(), radius, getColor()};
 }

 public void setColor(Color color) {
 }

 public void logInfo() {
  System.out.println(toString());
 }

 public void setSelected(boolean selected) {
  this.isSelected = selected;
 }

 public boolean isSelected() {
  return isSelected;
 }

 public void drawShadow(Graphics g) {
  g.setColor(new Color(0, 0, 0, 50));
  int x = getCenter().x - radius + 5;
  int y = getCenter().y - radius + 5;
  g.fillOval(x, y, radius * 2, radius * 2);
 }

 public void drawWithLabel(Graphics g) {
  draw(g);
  if (!label.isEmpty()) {
   g.setColor(Color.BLACK);
   g.drawString(label, getCenter().x, getCenter().y - radius - 5);
  }
 }

 public void setLabel(String label) {
  this.label = label;
 }

 public String getLabel() {
  return label;
 }

 public void setDraggable(boolean draggable) {
  this.draggable = draggable;
 }

 public boolean isDraggable() {
  return draggable;
 }

 public void changeOpacity(Graphics g) {
  Color color = getColor();
  g.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), (int) (alpha * 255)));
  draw(g);
 }

 public void rotate(int angle) {
  this.rotationAngle = angle;
 }

 public int getRotationAngle() {
  return rotationAngle;
 }

 public void applyRotation(Graphics g) {
  int x = getCenter().x;
  int y = getCenter().y;
  draw(g);
 }

 public void reset() {
  setStart(new Point(0, 0));
  setEnd(new Point(0, 0));
  setColor(Color.BLACK);
  radius = 0;
  label = "";
  draggable = true;
  alpha = 1.0f;
  rotationAngle = 0;
 }

 public void saveState() {
 }

 public void loadState() {
 }

 public void animate() {
 }

 public void animateBounce(int step) {
 }

 public void drawGrid(Graphics g) {
  g.setColor(Color.LIGHT_GRAY);
  for (int i = 0; i < 800; i += 20) {
   g.drawLine(i, 0, i, 600);
   g.drawLine(0, i, 800, i);
  }
 }

 public void logPosition() {
  System.out.println("Position: " + getCenter() + ", Radius: " + radius);
 }

 public void copyAttributes(FilledCircle target) {
  target.setColor(getColor());
  target.resize(radius);
  target.setLabel(label);
  target.setDraggable(draggable);
  target.setAlpha(alpha);
  target.rotate(rotationAngle);
 }

 public void moveTo(Point newCenter) {
  move(newCenter);
 }

 public void drawBorder(Graphics g) {
  int x = getCenter().x - radius;
  int y = getCenter().y - radius;
  g.setColor(Color.BLACK);
  g.drawOval(x, y, radius * 2, radius * 2);
 }

 public void changeRadius(int newRadius) {
  this.radius = newRadius;
 }

 public void changeColor(Color newColor) {
  setColor(newColor);
 }

 public void scale(float factor) {
  this.radius *= factor;
 }

 public void setAlpha(float alpha) {
  this.alpha = alpha;
 }

 public float getAlpha() {
  return alpha;
 }

 public boolean isInside(Point p) {
  return intersects(p);
 }

 public void drawFilledCircle(Graphics g) {
  draw(g);
 }

 public void displayInfo() {
  logInfo();
 }

 public void toggleSelect() {
  isSelected = !isSelected;
 }

 public boolean isOverlapping(FilledCircle other) {
  return intersects(other);
 }

 public void adjustPosition(int deltaX, int deltaY) {
  move(new Point(getCenter().x + deltaX, getCenter().y + deltaY));
 }

 public void resetPosition() {
  move(new Point(0, 0));
 }
}
