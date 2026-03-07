package entity;

import java.awt.image.BufferedImage;

public class Entity {
    public int x, y;
    public int speed;
    public double velocityY;
    /** When true, use left-facing sprites (e.g. jumpLeft); stays true until right is pressed. */
    public boolean facingLeft;
    public BufferedImage jump, jumpLeft, normal, normalLeft, walk, walkLeft, duck, downLeft;
    public String direction;
}