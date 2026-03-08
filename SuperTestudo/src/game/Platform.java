package game;

import java.awt.Color;
import java.awt.Graphics;

public class Platform extends Polygon{
    private final int platformWidth;
    private final int platformHeight;
    private final Color color;

    // public Platform(){
    //     super(new Point[]{


    //     }, position, rotation);
    // }
    public Platform(int x, int y, int platformWidth, int platformHeight, Color color) {
        super(
            new Point[] {
                new Point(0, 0),
                new Point(platformWidth, 0),
                new Point(platformWidth, platformHeight),
                new Point(0, platformHeight)
            },
            new Point(x, y),
            0
        );
        this.platformWidth = platformWidth;
        this.platformHeight = platformHeight;
        this.color = color;
    }

    public int getPlatformWidth() {
        return platformWidth;
    }

    public int getPlatformHeight() {
        return platformHeight;
    }

    //y value of the top edge of the platform
    public double getTopY() {
        return position.y;
    }

    //x value of the left edge of the platform
    public double getLeftX() {
        return position.x;
    }
    //x value of the right edge of the platform 
    public double getRightX() {
        return position.x + platformWidth;
    }

    public Polygon getPolygon() {
        return this;
    }

    public void paint(Graphics brush) {
        brush.setColor(color);
        Point[] points = getPoints();
        int[] xPoints = new int[points.length];
        int[] yPoints = new int[points.length];
        for (int i = 0; i < points.length; i++) {
            xPoints[i] = (int) points[i].x;
            yPoints[i] = (int) points[i].y;
        }
        brush.setColor(color);
        brush.fillPolygon(xPoints, yPoints, points.length);

        //outline the platform in black
        brush.setColor(Color.black);
        brush.drawPolygon(xPoints, yPoints, points.length);
    }
}

