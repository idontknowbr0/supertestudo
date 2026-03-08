package entity;

import java.awt.image.BufferedImage;

public class Entity {
    public int x, y;
    public boolean isGrounded;
    public int speed;
    public double velocityY;
    public boolean facingLeft;
    public BufferedImage jump, jumpLeft, normal, normalLeft, walk, walkLeft, duck, downLeft;
    public String direction;
}