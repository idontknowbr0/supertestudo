package game;

import java.awt.Color;
import java.awt.Graphics;


/**
 * Represents a rectangular platform in the game world that the player
 * can stand on and jump from. Extends Polygon so it participates in
 * the game's collision system.
 * 
 * @author Aanchal Puri
 */
public class Platform extends Polygon{
    private final int platformWidth;
    private final int platformHeight;
    private final Color color;

    /**
     * Constructs a Platform at the given world position with the specified
     * dimensions and color.
     *
     * @param x              the x coordinate of the platform's left edge
     * @param y              the y coordinate of the platform's top edge
     * @param platformWidth  the width of the platform in pixels
     * @param platformHeight the height of the platform in pixels
     * @param color          the fill color of the platform
     */
    public Platform(int x, int y, int platformWidth, int platformHeight, Color color) {
        super(
            new Point[] {
                new Point(0, 0),
                new Point(platformWidth, 0),
                new Point(platformWidth, platformHeight),
                new Point(0, platformHeight)
            },
            new Point(x, y),0

        );
        this.platformWidth = platformWidth;
        this.platformHeight = platformHeight;
        this.color = color;
    }

    /**
     * Returns the width of this platform.
     *
     * @return platform width in pixels
     */
    public int getPlatformWidth() {
        return platformWidth;
    }

    /** Returns the height of this platform.
     *
     * @return platform height in pixels
     */
    public int getPlatformHeight() {
        return platformHeight;
    }

    /** Returns the y coordinate of the top edge of this platform.
     *
     * @return top edge y in world coordinates
     */
    public double getTopY() {
        return position.y;
    }

    /**
     * Returns the x coordinate of the left edge of this platform.
     *
     * @return left edge x in world coordinates
     */
    public double getLeftX() {
        return position.x;
    }
    
    /**
     * Returns the x coordinate of the right edge of this platform.
     *
     * @return right edge x in world coordinates
     */
    public double getRightX() {
        return position.x + platformWidth;
    }

    /**
     * Returns this platform as a Polygon, used for collision detection.
     * @return this platform cast as a Polygon
     */
    public Polygon getPolygon() {
        return this;
    }

    /**
     * Paints the platform filled with its color and outlined in black.
     *
     * @param brush the Graphics context to paint with
     */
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

