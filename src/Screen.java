import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Point;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.LinkedList;
import java.awt.BasicStroke;
import java.awt.Graphics2D;
import javax.swing.JColorChooser;

public class Screen extends Canvas implements ComponentListener, MouseListener, MouseMotionListener {
    private static final long serialVersionUID = 1L;
    private Image offscreen;
    private Dimension dim;
    private LinkedList<Shape> shapes = new LinkedList<>();
    private Color currentColor = Color.RED;
    private int drawMode;
    private Point startPoint = new Point();
    private Point endPoint = new Point();
    private int lineThickness = 1;
    private int pointSize = 5; 
    private Eraser eraser;

    public static final int POINT = 1;
    public static final int LINE = 2;
    public static final int CIRCLE = 3;
    public static final int SQUARE = 4;
    public static final int FILLED_SQUARE = 5;
    public static final int ERASER = 6;
    public static final int STAR = 7;
    public static final int FILLED_CIRCLE = 8;

    public Screen() {
        addComponentListener(this);
        addMouseListener(this);
        addMouseMotionListener(this);
        setDrawMode(POINT);
        eraser = new Eraser(30);
        createOffscreenImage();
    }

    private void createOffscreenImage() {
        dim = getSize();
        offscreen = createImage(dim.width, dim.height);
        clearOffscreen();
    }

    public void save(String filename) {
        try (FileOutputStream fos = new FileOutputStream(new File(filename));
             DataOutputStream dos = new DataOutputStream(fos)) {
            dos.writeInt(shapes.size());
            for (Shape s : shapes) {
                dos.writeUTF(s.getType());
                dos.writeInt(s.getStart().x);
                dos.writeInt(s.getStart().y);
                dos.writeInt(s.getEnd().x);
                dos.writeInt(s.getEnd().y);
                dos.writeInt(s.getColor().getRGB());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void load(String filename) {
        try (FileInputStream fis = new FileInputStream(new File(filename));
             DataInputStream dis = new DataInputStream(fis)) {
            shapes.clear();
            int size = dis.readInt();
            for (int i = 0; i < size; i++) {
                String type = dis.readUTF();
                int x1 = dis.readInt();
                int y1 = dis.readInt();
                int x2 = dis.readInt();
                int y2 = dis.readInt();
                Color color = new Color(dis.readInt());
                shapes.add(new Shape(type, new Point(x1, y1), new Point(x2, y2), color));
            }
            repaint();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void clear() {
        shapes.clear();
        clearOffscreen();
        repaint();
    }

    public void setCurrentColor(Color color) {
        currentColor = color;
    }

    public void chooseColor() {
        Color newColor = JColorChooser.showDialog(this, "Choose a color", currentColor);
        if (newColor != null) {
            setCurrentColor(newColor);
        }
    }

    public void setDrawMode(int mode) {
        drawMode = mode;
    }

    public void setLineThickness(int thickness) {
        lineThickness = thickness;
    }

    public void setPointSize(int size) { 
        pointSize = size;
    }

    @Override
    public void paint(Graphics g) {
        if (offscreen == null) {
            createOffscreenImage();
        }
        clearOffscreen();
        drawShapes(offscreen.getGraphics());
        g.drawImage(offscreen, 0, 0, this);
        drawPreview(g);
    }

    @Override
    public void update(Graphics g) {
        paint(g);
    }

    private void clearOffscreen() {
        if (offscreen != null) {
            Graphics bg = offscreen.getGraphics();
            bg.setColor(Color.WHITE);
            bg.fillRect(0, 0, dim.width, dim.height);
        }
    }

    private void drawShapes(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setStroke(new BasicStroke(lineThickness));

        for (Shape s : shapes) {
            g.setColor(s.getColor());
            switch (s.getType()) {
                case "point":
                    g.fillRect(s.getStart().x - pointSize / 2, s.getStart().y - pointSize / 2, pointSize, pointSize);
                    break;
                case "line":
                    g2d.drawLine(s.getStart().x, s.getStart().y, s.getEnd().x, s.getEnd().y);
                    break;
                case "circle":
                    int diameter = (int) Math.sqrt(Math.pow(s.getEnd().x - s.getStart().x, 2) +
                                                    Math.pow(s.getEnd().y - s.getStart().y, 2));
                    g2d.drawOval(s.getStart().x - diameter / 2, s.getStart().y - diameter / 2, diameter, diameter);
                    break;
                case "filled_circle":
                    int filledDiameter = (int) Math.sqrt(Math.pow(s.getEnd().x - s.getStart().x, 2) +
                                                          Math.pow(s.getEnd().y - s.getStart().y, 2));
                    g2d.fillOval(s.getStart().x - filledDiameter / 2, s.getStart().y - filledDiameter / 2, filledDiameter, filledDiameter);
                    break;
                case "square":
                    int size = Math.max(Math.abs(s.getEnd().x - s.getStart().x), 
                                        Math.abs(s.getEnd().y - s.getStart().y));
                    g2d.drawRect(s.getStart().x, s.getStart().y, size, size);
                    break;
                case "filled_square":
                    int filledSize = Math.max(Math.abs(s.getEnd().x - s.getStart().x), 
                                                Math.abs(s.getEnd().y - s.getStart().y));
                    g2d.fillRect(s.getStart().x, s.getStart().y, filledSize, filledSize);
                    break;
                case "star":
                    drawStar(g2d, s.getStart(), s.getEnd());
                    break;
            }
        }
    }

    private void drawPreview(Graphics g) {
        g.setColor(currentColor);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setStroke(new BasicStroke(lineThickness));

        switch (drawMode) {
            case LINE:
                g2d.drawLine(startPoint.x, startPoint.y, endPoint.x, endPoint.y);
                break;
            case CIRCLE:
                int diameter = (int) Math.sqrt(Math.pow(endPoint.x - startPoint.x, 2) +
                                                Math.pow(endPoint.y - startPoint.y, 2));
                g2d.drawOval(startPoint.x - diameter / 2, startPoint.y - diameter / 2, diameter, diameter);
                break;
            case SQUARE:
                int size = Math.max(Math.abs(endPoint.x - startPoint.x), 
                                    Math.abs(endPoint.y - startPoint.y));
                g2d.drawRect(startPoint.x, startPoint.y, size, size);
                break;
            case FILLED_SQUARE:
                int filledSize = Math.max(Math.abs(endPoint.x - startPoint.x), 
                                           Math.abs(endPoint.y - startPoint.y));
                g2d.fillRect(startPoint.x, startPoint.y, filledSize, filledSize);
                break;
            case STAR:
                drawStar(g2d, startPoint, endPoint);
                break;
            case FILLED_CIRCLE:
                int filledDiameter = (int) Math.sqrt(Math.pow(endPoint.x - startPoint.x, 2) +
                                                      Math.pow(endPoint.y - startPoint.y, 2));
                g2d.fillOval(startPoint.x - filledDiameter / 2, startPoint.y - filledDiameter / 2, filledDiameter, filledDiameter);
                break;
        }
    }

    private void drawStar(Graphics2D g2d, Point p1, Point p2) {
        int radius = (int) p1.distance(p2) / 2;
        int centerX = (p1.x + p2.x) / 2;
        int centerY = (p1.y + p2.y) / 2;
        int[] xPoints = new int[10];
        int[] yPoints = new int[10];

        for (int i = 0; i < 10; i++) {
            double angle = i * Math.PI / 5 + Math.PI / 2;
            int r = (i % 2 == 0) ? radius : radius / 2;
            xPoints[i] = (int) (centerX + r * Math.cos(angle));
            yPoints[i] = (int) (centerY - r * Math.sin(angle));
        }
        g2d.drawPolygon(xPoints, yPoints, 10);
    }

    @Override
    public void componentResized(ComponentEvent e) {
        createOffscreenImage();
        repaint();
    }

    @Override
    public void mousePressed(MouseEvent e) {
        startPoint = e.getPoint();
        endPoint = startPoint;
        if (drawMode == ERASER) {
            eraser.setPosition(startPoint);
            eraser.eraseShapes(shapes); 
        } else {
            shapes.add(new Shape(getShapeType(), startPoint, endPoint, currentColor));
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        endPoint = e.getPoint();
        if (drawMode != ERASER) {
            shapes.getLast().setEnd(endPoint);
        }
        repaint();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        endPoint = e.getPoint();
        if (drawMode == ERASER) {
            eraser.setPosition(endPoint);
            eraser.eraseShapes(shapes); 
        } else {
            if (!shapes.isEmpty()) {
                shapes.getLast().setEnd(endPoint);
            }
        }
        repaint();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
    }

    @Override
    public void componentShown(ComponentEvent e) {
    }

    @Override
    public void componentHidden(ComponentEvent e) {
    }

    @Override
    public void componentMoved(ComponentEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    public String getShapeType() {
        switch (drawMode) {
            case POINT:
                return "point";
            case LINE:
                return "line";
            case CIRCLE:
                return "circle";
            case SQUARE:
                return "square";
            case FILLED_SQUARE:
                return "filled_square";
            case STAR:
                return "star";
            case FILLED_CIRCLE:
                return "filled_circle";
            default:
                return "";
        }
    }
}