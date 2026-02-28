	import java.awt.Color;
	import java.awt.Graphics;
	import java.awt.Point;
	
	public class Line {
	    private Point start;
	    private Point end;
	    private Color color;
	
	    public Line(Point start, Point end, Color color) {
	        this.start = start;
	        this.end = end;
	        this.color = color;
	    }
	
	    public void draw(Graphics g) {
	        g.setColor(color);
	        g.drawLine(start.x, start.y, end.x, end.y);
	    }
	
	    public Color getColor() {
	        return color;
	    }
	
	    public Point getStart() {
	        return start;
	    }
	
	    public Point getEnd() {
	        return end;
	    }
	
	    public void setColor(Color color) {
	        this.color = color;
	    }
	
	    public void setStart(Point start) {
	        this.start = start;
	    }
	
	    public void setEnd(Point end) {
	        this.end = end;
	    }
	
	    public double length() {
	        return start.distance(end);
	    }
	
	    public double slope() {
	        if (end.x - start.x == 0) {
	            throw new ArithmeticException("Slope is undefined for a vertical line.");
	        }
	        return (double) (end.y - start.y) / (end.x - start.x);
	    }
	
	    public String toString() {
	        return "Line [start=" + start + ", end=" + end + ", color=" + color + "]";
	    }
	
	    public String getSlopeInfo() {
	        try {
	            double slopeValue = slope();
	            return String.format("Slope: %.2f", slopeValue);
	        } catch (ArithmeticException e) {
	            return "Slope is undefined (vertical line).";
	        }
	    }
	
	    public Point getMidpoint() {
	        int midX = (start.x + end.x) / 2;
	        int midY = (start.y + end.y) / 2;
	        return new Point(midX, midY);
	    }
	
	    public boolean isPointOnLine(Point p) {
	        double d1 = start.distance(p);
	        double d2 = end.distance(p);
	        double lineLength = length();
	        return Math.abs((d1 + d2) - lineLength) < 1e-6;
	    }
	
	    public boolean isVertical() {
	        return start.x == end.x;
	    }
	
	    public boolean isHorizontal() {
	        return start.y == end.y;
	    }
	
	    public void translate(int dx, int dy) {
	        start.translate(dx, dy);
	        end.translate(dx, dy);
	    }
	
	    public Line clone() {
	        return new Line(new Point(start), new Point(end), new Color(color.getRGB()));
	    }
	
	    public double distanceFromPoint(Point p) {
	        if (isVertical()) {
	            return Math.abs(p.x - start.x);
	        }
	        if (isHorizontal()) {
	            return Math.abs(p.y - start.y);
	        }
	        double slope = slope();
	        double intercept = start.y - (slope * start.x);
	        double perpendicularSlope = -1 / slope;
	        double perpendicularIntercept = p.y - (perpendicularSlope * p.x);
	        double intersectionX = (perpendicularIntercept - intercept) / (slope - perpendicularSlope);
	        double intersectionY = slope * intersectionX + intercept;
	        return Math.sqrt(Math.pow(intersectionX - p.x, 2) + Math.pow(intersectionY - p.y, 2));
	    }
	
	    public boolean intersects(Line other) {
	        double a1 = end.y - start.y;
	        double b1 = start.x - end.x;
	        double c1 = a1 * start.x + b1 * start.y;
	
	        double a2 = other.end.y - other.start.y;
	        double b2 = other.start.x - other.end.x;
	        double c2 = a2 * other.start.x + b2 * other.start.y;
	
	        double denominator = a1 * b2 - a2 * b1;
	
	        if (denominator == 0) {
	            return false; 
	        }
	
	        double intersectionX = (b2 * c1 - b1 * c2) / denominator;
	        double intersectionY = (a1 * c2 - a2 * c1) / denominator;
	
	        boolean onLine1 = isPointOnLine(new Point((int) intersectionX, (int) intersectionY));
	        boolean onLine2 = other.isPointOnLine(new Point((int) intersectionX, (int) intersectionY));
	
	        return onLine1 && onLine2;
	    }
	
	    public void rotate(Point pivot, double angle) {
	        double radians = Math.toRadians(angle);
	        int newStartX = (int) (Math.cos(radians) * (start.x - pivot.x) - Math.sin(radians) * (start.y - pivot.y) + pivot.x);
	        int newStartY = (int) (Math.sin(radians) * (start.x - pivot.x) + Math.cos(radians) * (start.y - pivot.y) + pivot.y);
	        int newEndX = (int) (Math.cos(radians) * (end.x - pivot.x) - Math.sin(radians) * (end.y - pivot.y) + pivot.x);
	        int newEndY = (int) (Math.sin(radians) * (end.x - pivot.x) + Math.cos(radians) * (end.y - pivot.y) + pivot.y);
	        start = new Point(newStartX, newStartY);
	        end = new Point(newEndX, newEndY);
	    }
	
	    public void scale(double factor) {
	        int midX = (start.x + end.x) / 2;
	        int midY = (start.y + end.y) / 2;
	        int newStartX = (int) (midX + (start.x - midX) * factor);
	        int newStartY = (int) (midY + (start.y - midY) * factor);
	        int newEndX = (int) (midX + (end.x - midX) * factor);
	        int newEndY = (int) (midY + (end.y - midY) * factor);
	        start = new Point(newStartX, newStartY);
	        end = new Point(newEndX, newEndY);
	    }
	
	    public String getCoordinates() {
	        return String.format("Start: (%d, %d), End: (%d, %d)", start.x, start.y, end.x, end.y);
	    }
	
	    public boolean isEqual(Line other) {
	        return start.equals(other.start) && end.equals(other.end) && color.equals(other.color);
	    }
	}
