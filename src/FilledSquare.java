	import java.awt.Color;
	import java.awt.Graphics;
	import java.awt.Point;
	import java.awt.event.MouseEvent;
	import java.awt.event.MouseListener;
	import java.awt.event.MouseMotionListener;
	import javax.swing.JComponent;
	
	public class FilledSquare extends Shape implements MouseListener, MouseMotionListener {
	    private boolean isSelected;
	    private Point dragStartPoint;
	    private String label;
	    private boolean draggable;
	    private float alpha;
	    private int rotationAngle;
	
	    public FilledSquare(Point start, Point end, Color color) {
	        super("filled_square", start, end, color);
	        this.isSelected = false;
	        this.dragStartPoint = null;
	        this.label = "";
	        this.draggable = true;
	        this.alpha = 1.0f;
	        this.rotationAngle = 0;
	    }
	
	    @Override
	    public void draw(Graphics g) {
	        int size = Math.max(Math.abs(getEnd().x - getStart().x), Math.abs(getEnd().y - getStart().y));
	        g.setColor(getColor());
	        g.fillRect(getStart().x, getStart().y, size, size);
	        if (isSelected) {
	            g.setColor(Color.BLACK);
	            g.drawRect(getStart().x, getStart().y, size, size);
	        }
	        drawWithLabel(g);
	    }
	
	    public boolean contains(Point p) {
	        int size = Math.max(Math.abs(getEnd().x - getStart().x), Math.abs(getEnd().y - getStart().y));
	        return p.x >= getStart().x && p.x <= getStart().x + size &&
	               p.y >= getStart().y && p.y <= getStart().y + size;
	    }
	
	    public void setSelected(boolean selected) {
	        this.isSelected = selected;
	    }
	
	    public boolean isSelected() {
	        return isSelected;
	    }
	
	    @Override
	    public void mousePressed(MouseEvent e) {
	        if (contains(e.getPoint())) {
	            dragStartPoint = e.getPoint();
	            setSelected(true);
	        } else {
	            setSelected(false);
	        }
	    }
	
	    @Override
	    public void mouseDragged(MouseEvent e) {
	        if (isSelected && dragStartPoint != null) {
	            int deltaX = e.getX() - dragStartPoint.x;
	            int deltaY = e.getY() - dragStartPoint.y;
	
	            Point newStart = new Point(getStart().x + deltaX, getStart().y + deltaY);
	            setStart(newStart);
	            setEnd(new Point(newStart.x + Math.abs(getEnd().x - getStart().x), newStart.y + Math.abs(getEnd().y - getStart().y)));
	            dragStartPoint = e.getPoint();
	        }
	    }
	
	    @Override
	    public void mouseReleased(MouseEvent e) {
	        dragStartPoint = null;
	    }
	
	    @Override
	    public void mouseMoved(MouseEvent e) {
	    }
	
	    @Override
	    public void mouseClicked(MouseEvent e) {
	    }
	
	    @Override
	    public void mouseEntered(MouseEvent e) {
	    }
	
	    @Override
	    public void mouseExited(MouseEvent e) {
	    }
	
	    public void resize(int newSize) {
	        Point newEnd = new Point(getStart().x + newSize, getStart().y + newSize);
	        setEnd(newEnd);
	    }
	
	    public void changeColor(Color newColor) {
	        
	    }
	
	    public void rotate(int angle) {
	        this.rotationAngle = angle;
	    }
	
	    public void setTransparency(float alpha) {
	        this.alpha = alpha;
	    }
	
	    public void drawBorder(Graphics g) {
	        int size = Math.max(Math.abs(getEnd().x - getStart().x), Math.abs(getEnd().y - getStart().y));
	        g.setColor(Color.BLACK);
	        g.drawRect(getStart().x, getStart().y, size, size);
	    }
	
	    public void fill(Graphics g) {
	        int size = Math.max(Math.abs(getEnd().x - getStart().x), Math.abs(getEnd().y - getStart().y));
	        g.setColor(getColor());
	        g.fillRect(getStart().x, getStart().y, size, size);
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
	
	    public void drawWithLabel(Graphics g) {
	        draw(g);
	        if (!label.isEmpty()) {
	            g.setColor(Color.BLACK);
	            g.drawString(label, getStart().x, getStart().y - 5);
	        }
	    }
	
	    public void saveState() {
	    }
	
	    public void loadState() {
	    }
	
	    public void animate() {
	    }
	
	    public FilledSquare(Point start, Color color) {
	        this(start, start, color);
	    }
	
	    public FilledSquare(int x, int y, Color color) {
	        this(new Point(x, y), new Point(x, y), color);
	    }
	
	    public void setAlpha(float alpha) {
	        this.alpha = alpha;
	    }
	
	    public float getAlpha() {
	        return alpha;
	    }
	
	    public int getRotationAngle() {
	        return rotationAngle;
	    }
	
	    public void applyRotation(Graphics g) {
	        int size = Math.max(Math.abs(getEnd().x - getStart().x), Math.abs(getEnd().y - getStart().y));
	        int centerX = getStart().x + size / 2;
	        int centerY = getStart().y + size / 2;
	      
	        draw(g);
	      
	    }
	
	    public void animateBounce(int step) {
	        // Implement bounce animation logic
	    }
	
	    public void changeOpacity(Graphics g) {
	        Color color = getColor();
	        g.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), (int) (alpha * 255)));
	        draw(g);
	    }
	
	    public void reset() {
	        setStart(new Point(0, 0));
	        setEnd(new Point(0, 0));
	        
	        label = "";
	        draggable = true;
	        alpha = 1.0f;
	        rotationAngle = 0;
	    }
	
	    public void copy() {
	        FilledSquare copy = new FilledSquare(getStart(), getEnd(), getColor());
	        copy.setLabel(label);
	        copy.setDraggable(draggable);
	        copy.setTransparency(alpha);
	        copy.rotate(rotationAngle);
	    }
	
	    public void paste(FilledSquare target) {
	        target.setStart(getStart());
	        target.setEnd(getEnd());
	        target.setLabel(label);
	        target.setDraggable(draggable);
	        target.setTransparency(alpha);
	        target.rotate(rotationAngle);
	    }
	
	    public void drawShadow(Graphics g) {
	        g.setColor(new Color(0, 0, 0, 50));
	        g.fillRect(getStart().x + 5, getStart().y + 5, Math.max(Math.abs(getEnd().x - getStart().x), Math.abs(getEnd().y - getStart().y)), Math.max(Math.abs(getEnd().x - getStart().x), Math.abs(getEnd().y - getStart().y)));
	    }
	
	    public void drawGrid(Graphics g) {
	        g.setColor(Color.LIGHT_GRAY);
	        for (int i = 0; i < 800; i += 20) {
	            g.drawLine(i, 0, i, 600);
	            g.drawLine(0, i, 800, i);
	        }
	    }
	}
