package entity;

import java.awt.image.BufferedImage;

/**
 * Base class for all entities in the game (player, enemies, etc.).
 * Holds shared fields for position, movement state, and sprite images.
 * 
 * @author Sophia Cheng
 */
public class Entity {
    public int x, y;
    public boolean isGrounded;
    public int speed;
    public double velocityY;
    public boolean facingLeft;
    public BufferedImage jump, jumpLeft, normal, normalLeft, walk, walkLeft, duck, downLeft;
    public String direction;
}