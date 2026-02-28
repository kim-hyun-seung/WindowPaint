import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

public class Shape {
    private String type;
    private Point start;
    private Point end;
    private Color color;

    public Shape(String type, Point start, Point end, Color color) {
        this.type = type;
        this.start = start;
        this.end = end;
        this.color = color;
    }

    public String getType() {
        return type;
    }

    public Point getStart() {
        return start;
    }

    public Point getEnd() {
        return end;
    }

    public Color getColor() {
        return color;
    }

    public void setStart(Point start) {
        this.start = start;
    }

    public void setEnd(Point end) {
        this.end = end;
    }

    public void draw(Graphics g) {
    }

    public void drawFilledCircle(Graphics g) {
        Point center = getStart();
        int radius = getRadius();
        g.setColor(color);
        g.fillOval(center.x - radius, center.y - radius, radius * 2, radius * 2);
    }

    public int getRadius() {
        return (int) (start.distance(end) / 2);
    }

    public int getSize() {
        return Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
    }

    public boolean isPointNear(Point point, int eraseSize) {
        switch (type) {
            case "point":
                return point.distance(start) <= eraseSize;
            case "line":
                return pointToLineDistance(point, start, end) <= eraseSize;
            case "circle":
                return point.distance(start) <= getRadius() + eraseSize;
            case "square":
                return isPointInsideSquare(point, eraseSize);
            case "star":
                return isPointInsideStar(point);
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

    private boolean isPointInsideSquare(Point p, int eraseSize) {
        int minX = Math.min(start.x, end.x) - eraseSize;
        int minY = Math.min(start.y, end.y) - eraseSize;
        int maxX = Math.max(start.x, end.x) + eraseSize;
        int maxY = Math.max(start.y, end.y) + eraseSize;
        return (p.x >= minX && p.x <= maxX) && (p.y >= minY && p.y <= maxY);
    }

    private boolean isPointInsideStar(Point p) {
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
        return isPointInsidePolygon(p, xPoints, yPoints);
    }

    private boolean isPointInsidePolygon(Point p, int[] xPoints, int[] yPoints) {
        int n = xPoints.length;
        boolean inside = false;
        for (int i = 0, j = n - 1; i < n; j = i++) {
            if ((yPoints[i] > p.y) != (yPoints[j] > p.y) &&
                (p.x < (xPoints[j] - xPoints[i]) * (p.y - yPoints[i]) / (yPoints[j] - yPoints[i]) + xPoints[i])) {
                inside = !inside;
            }
        }
        return inside;
    }
}
