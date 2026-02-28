import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;

public class Star {
    private Point center;
    private Point end;
    private Color color;

    public Star(Point center, Point end, Color color) {
        this.center = center;
        this.end = end;
        this.color = color;
    }

    public void draw(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(color);
        double radius = center.distance(end) / 2;
        double angle = Math.PI / 5;

        int[] xPoints = new int[10];
        int[] yPoints = new int[10];

        for (int i = 0; i < 10; i++) {
            double currentRadius = (i % 2 == 0) ? radius : radius / 2.5;
            xPoints[i] = (int) (center.x + currentRadius * Math.cos(angle * i));
            yPoints[i] = (int) (center.y + currentRadius * Math.sin(angle * i));
        }
        g2d.drawPolygon(xPoints, yPoints, 10);
        fillStar(g2d, xPoints, yPoints);
    }

    private void fillStar(Graphics2D g2d, int[] xPoints, int[] yPoints) {
        g2d.setColor(color.brighter());
        g2d.fillPolygon(xPoints, yPoints, 10);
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
    }

    public Point getEnd() {
        return end;
    }

    public void setEnd(Point end) {
        this.end = end;
    }

    public double calculateArea() {
        double radius = center.distance(end) / 2;
        double area = (5.0 / 2) * radius * radius * Math.sin(2 * Math.PI / 5);
        return area;
    }

    public boolean contains(Point p) {
        double radius = center.distance(end) / 2;
        return center.distance(p) <= radius;
    }

    public void move(Point newCenter) {
        this.center = newCenter;
    }

    public void resize(Point newEnd) {
        this.end = newEnd;
    }

    public void rotate(double angle) {
        double radius = center.distance(end) / 2;
        double radians = Math.toRadians(angle);
        double cosTheta = Math.cos(radians);
        double sinTheta = Math.sin(radians);
        Point newEnd = new Point((int) (center.x + radius * cosTheta), (int) (center.y + radius * sinTheta));
        this.end = newEnd;
    }

    public double calculatePerimeter() {
        double radius = center.distance(end) / 2;
        return 5 * (2 * radius * Math.sin(Math.PI / 5));
    }

    public boolean intersects(Star other) {
        double distanceBetweenCenters = center.distance(other.getCenter());
        double radiusSum = (center.distance(end) / 2) + (other.getCenter().distance(other.getEnd()) / 2);
        return distanceBetweenCenters <= radiusSum;
    }

    public String getInfo() {
        return "Star: Center(" + center.x + ", " + center.y + "), End(" + end.x + ", " + end.y + "), Color(" + color + ")";
    }

    public Point getTip(int index) {
        double radius = center.distance(end) / 2;
        double angle = Math.PI / 5;
        double currentRadius = (index % 2 == 0) ? radius : radius / 2.5;
        int x = (int) (center.x + currentRadius * Math.cos(angle * index));
        int y = (int) (center.y + currentRadius * Math.sin(angle * index));
        return new Point(x, y);
    }

    public void drawOutline(Graphics g, Color outlineColor, int thickness) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setColor(outlineColor);
        double radius = center.distance(end) / 2;
        double angle = Math.PI / 5;
        
        int[] xPoints = new int[10];
        int[] yPoints = new int[10];

        for (int i = 0; i < 10; i++) {
            double currentRadius = (i % 2 == 0) ? radius : radius / 2.5;
            xPoints[i] = (int) (center.x + currentRadius * Math.cos(angle * i));
            yPoints[i] = (int) (center.y + currentRadius * Math.sin(angle * i));
        }

        for (int i = 0; i < thickness; i++) {
            g2d.drawPolygon(xPoints, yPoints, 10);
            adjustPolygonPoints(xPoints, yPoints, i);
        }

       g2d.dispose();
    }

    private void adjustPolygonPoints(int[] xPoints, int[] yPoints, int offset) {
        double radius = center.distance(end) / 2;
        for (int i = 0; i < xPoints.length; i++) {
            double angle = Math.atan2(yPoints[i] - center.y, xPoints[i] - center.x);
            xPoints[i] += (int) (offset * Math.cos(angle));
            yPoints[i] += (int) (offset * Math.sin(angle));
        }
    }
    public void reflectHorizontally() {
        center.y = -center.y;
        end.y = -end.y;
    }
    public void reflectVertically() {
        center.x = -center.x;
        end.x = -end.x;
    }
    public void scale(double factor) {
        double radius = center.distance(end) / 2;
        Point newEnd = new Point((int) (center.x + radius * factor), (int) (center.y + radius * factor));
        this.end = newEnd;
    }
}
