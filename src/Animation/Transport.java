package Animation;

import java.awt.*;

public class Transport {
    private int x, y;
    private int targetX, targetY;
    private int dx, dy;
    private Color color;
    private ShapeType shapeType;

    public enum ShapeType {
        CIRCLE, TRIANGLE, SQUARE
    }

    public Transport(int startX, int startY, int targetX, int targetY, Color color, ShapeType shapeType) {
        this.x = startX;
        this.y = startY;
        this.targetX = targetX;
        this.targetY = targetY;
        this.color = color;
        this.shapeType = shapeType;

        int distance = (int) Math.sqrt(Math.pow(targetX - startX, 2) + Math.pow(targetY - startY, 2));
        dx = (targetX - startX) / distance;
        dy = (targetY - startY) / distance;
    }

    public boolean move() {
        int distance = (int) Math.sqrt(Math.pow(targetX - x, 2) + Math.pow(targetY - y, 2));
        if (distance < 5) {
            x = targetX;
            y = targetY;
            return true;
        }
        double speed = 5.0;
        dx = (int) ((targetX - x) * speed / distance);
        dy = (int) ((targetY - y) * speed / distance);

        x += dx;
        y += dy;
        return false;
    }



    public void draw(Graphics2D g2d) {
        g2d.setColor(color);
        switch (shapeType) {
            case CIRCLE:
                g2d.fillOval(x, y, 10, 10);
                break;
            case TRIANGLE:
                int[] xPoints = {x, x - 5, x + 5};
                int[] yPoints = {y, y + 10, y + 10};
                g2d.fillPolygon(xPoints, yPoints, 3);
                break;
            case SQUARE:
                g2d.fillRect(x, y, 10, 10);
                break;
        }
    }
}
