import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

public class Square {
    private Point start;
    private Point end;
    private Color color;

    public Square(Point start, Point end, Color color) {
        this.start = start;
        this.end = end;
        this.color = color;
    }

    public void draw(Graphics g) {
        g.setColor(color);
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        g.drawRect(start.x, start.y, size, size);
    }

    public void fill(Graphics g) {
        g.setColor(color);
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        g.fillRect(start.x, start.y, size, size);
    }

    public boolean contains(Point p) {
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        return p.x >= start.x && p.x <= start.x + size &&
               p.y >= start.y && p.y <= start.y + size;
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

    public double getArea() {
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        return size * size;
    }

    public double getPerimeter() {
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        return 4 * size;
    }

    public void move(int dx, int dy) {
        start.translate(dx, dy);
        end.translate(dx, dy);
    }

    public void resize(double scaleFactor) {
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        int newSize = (int) (size * scaleFactor);
        end = new Point(start.x + newSize, start.y + newSize);
    }

    public void drawOutline(Graphics g, Color outlineColor, int thickness) {
        Graphics g2d = (Graphics) g.create();
        g2d.setColor(outlineColor);
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        for (int i = 0; i < thickness; i++) {
            g2d.drawRect(start.x - i, start.y - i, size + i * 2, size + i * 2);
        }
        g2d.dispose();
    }

    public String getInfo() {
        return "Square: Start(" + start.x + ", " + start.y + "), End(" + end.x + ", " + end.y + "), Color(" + color + ")";
    }

    public Point getCenter() {
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        int centerX = start.x + size / 2;
        int centerY = start.y + size / 2;
        return new Point(centerX, centerY);
    }

    public void rotate(double angle) {
        Point center = getCenter();
        double radians = Math.toRadians(angle);
        double cosTheta = Math.cos(radians);
        double sinTheta = Math.sin(radians);
        int newStartX = (int) (cosTheta * (start.x - center.x) - sinTheta * (start.y - center.y) + center.x);
        int newStartY = (int) (sinTheta * (start.x - center.x) + cosTheta * (start.y - center.y) + center.y);
        int newEndX = (int) (cosTheta * (end.x - center.x) - sinTheta * (end.y - center.y) + center.x);
        int newEndY = (int) (sinTheta * (end.x - center.x) + cosTheta * (end.y - center.y) + center.y);
        start = new Point(newStartX, newStartY);
        end = new Point(newEndX, newEndY);
    }

    public boolean intersects(Square other) {
        int thisSize = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        int otherSize = Math.max(Math.abs(other.end.x - other.start.x), Math.abs(other.end.y - other.start.y));
        return this.start.x < other.start.x + otherSize &&
               this.start.x + thisSize > other.start.x &&
               this.start.y < other.start.y + otherSize &&
               this.start.y + thisSize > other.start.y;
    }

    public void reflectHorizontally() {
        start.y = -start.y;
        end.y = -end.y;
    }

    public void reflectVertically() {
        start.x = -start.x;
        end.x = -end.x;
    }

    public void translateTo(Point newStart) {
        int dx = newStart.x - start.x;
        int dy = newStart.y - start.y;
        move(dx, dy);
    }

    public void setEndFromCenter(Point center) {
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        end = new Point(center.x + size / 2, center.y + size / 2);
    }

    public void fillWithPattern(Graphics g, Color patternColor, int patternSize) {
        g.setColor(patternColor);
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        for (int i = 0; i < size; i += patternSize) {
            g.drawLine(start.x + i, start.y, start.x + i, start.y + size);
            g.drawLine(start.x, start.y + i, start.x + size, start.y + i);
        }
    }

    public void setOutlineThickness(Graphics g, int thickness) {
        
    }

    public void fillWithGradient(Graphics g, Color color1, Color color2) {
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        for (int i = 0; i < size; i++) {
            int red = (int) (color1.getRed() + (color2.getRed() - color1.getRed()) * (i / (float) size));
            int green = (int) (color1.getGreen() + (color2.getGreen() - color1.getGreen()) * (i / (float) size));
            int blue = (int) (color1.getBlue() + (color2.getBlue() - color1.getBlue()) * (i / (float) size));
            g.setColor(new Color(red, green, blue));
            g.fillRect(start.x, start.y + i, size, 1);
        }
    }

    public boolean isPointInside(Point p) {
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        return p.x > start.x && p.x < start.x + size && p.y > start.y && p.y < start.y + size;
    }

    public void moveTo(Point newStart) {
        int dx = newStart.x - start.x;
        int dy = newStart.y - start.y;
        move(dx, dy);
    }

    public void expand(int amount) {
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        end = new Point(end.x + amount, end.y + amount);
    }

    public void shrink(int amount) {
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        end = new Point(end.x - amount, end.y - amount);
    }

    public void drawDashed(Graphics g, float dashLength) {
        g.setColor(color);
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        for (int i = 0; i < size; i += dashLength * 2) {
        }
    }
    public String getShapeType() {
        return "Square";
    }

    public void changeColor(Color newColor) {
        this.color = newColor;
    }

    public double calculateDiagonal() {
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        return Math.sqrt(2) * size;
    }

    public void copyTo(Square target) {
        target.setStart(new Point(start));
        target.setEnd(new Point(end));
        target.setColor(new Color(color.getRGB()));
    }

    public void resetPosition(Point newStart) {
        int dx = newStart.x - start.x;
        int dy = newStart.y - start.y;
        move(dx, dy);
    }

    public void rotateAround(Point pivot, double angle) {
        double radians = Math.toRadians(angle);
        double cosTheta = Math.cos(radians);
        double sinTheta = Math.sin(radians);

        int newStartX = (int) (cosTheta * (start.x - pivot.x) - sinTheta * (start.y - pivot.y) + pivot.x);
        int newStartY = (int) (sinTheta * (start.x - pivot.x) + cosTheta * (start.y - pivot.y) + pivot.y);
        int newEndX = (int) (cosTheta * (end.x - pivot.x) - sinTheta * (end.y - pivot.y) + pivot.x);
        int newEndY = (int) (sinTheta * (end.x - pivot.x) + cosTheta * (end.y - pivot.y) + pivot.y);

        start = new Point(newStartX, newStartY);
        end = new Point(newEndX, newEndY);
    }

    public void scaleFromCenter(double scaleFactor) {
        Point center = getCenter();
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        int newSize = (int) (size * scaleFactor);
        int newEndX = center.x + newSize / 2;
        int newEndY = center.y + newSize / 2;
        start = new Point(center.x - newSize / 2, center.y - newSize / 2);
        end = new Point(newEndX, newEndY);
    }

    public void combineWith(Square other) {
        int newStartX = Math.min(start.x, other.start.x);
        int newStartY = Math.min(start.y, other.start.y);
        int newEndX = Math.max(end.x, other.end.x);
        int newEndY = Math.max(end.y, other.end.y);
        start = new Point(newStartX, newStartY);
        end = new Point(newEndX, newEndY);
    }

    public void rotate90Degrees() {
        Point center = getCenter();
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        start = new Point(center.x - size / 2, center.y + size / 2);
        end = new Point(center.x + size / 2, center.y - size / 2);
    }

    public void fillWithTexture(Graphics g, int textureSize) {
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        for (int i = 0; i < size; i += textureSize) {
            for (int j = 0; j < size; j += textureSize) {
                g.setColor((i / textureSize + j / textureSize) % 2 == 0 ? Color.LIGHT_GRAY : Color.DARK_GRAY);
                g.fillRect(start.x + i, start.y + j, textureSize, textureSize);
            }
        }
    }

    public void skew(double skewFactor) {
        int size = Math.max(Math.abs(end.x - start.x), Math.abs(end.y - start.y));
        end = new Point(end.x + (int) (size * skewFactor), end.y);
    }

    public void resetColor() {
        this.color = Color.BLACK; 
    }

    public boolean isSquare() {
        return Math.abs(end.x - start.x) == Math.abs(end.y - start.y);
    }

    public void clear(Graphics g) {
        g.clearRect(start.x, start.y, Math.max(end.x - start.x, end.y - start.y), Math.max(end.x - start.x, end.y - start.y));
    }
}
