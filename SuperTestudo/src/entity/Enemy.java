package entity;

import game.Platform;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

/** Represents an enemy (Super Mario) in the SuperTestudo game.
 * Enemy Marios walk back and forth on a given platform, and can be defeated
 * by the player (Testudo) jumping on top of them. If the player collides with the
 * enemy from the side, the player gets a warning message in the console.
 * 
 * @author Aanchal Puri, Emilio Difilippantonio
 */

public class Enemy {
    private static final int SPEED = 2;
    private static final int WIDTH = 36;
    private static final int HEIGHT = 36;

    private double leftX, rightX, topY, bottomY;
    private boolean alive;
    private boolean movingRight;
    private Platform platform;

    // for shrink-on-death animation
    private boolean dying = false;
    private int deathCooldown = 0;
    private int currentWidth;

    private BufferedImage imgLeft, imgRight, imgDead;


    /** Constructs an Enemy on the given platform.
     * The enemy starts at the left edge of the platform and moves left and right by default values.
     *
     * @param platform the platform the enemy patrols on
     */
    public Enemy(Platform platform) {
        this.platform = platform;
        this.leftX = platform.getLeftX();
        this.rightX = leftX + WIDTH;
        this.topY = platform.getTopY() - HEIGHT;
        this.bottomY = platform.getTopY();
        this.alive = true;
        this.movingRight = false;
        this.currentWidth = WIDTH;
        loadImages();
    }

    /** Loads the enemy image from the resources folder.
     */
    private void loadImages() {
        try {
            BufferedImage sheet = ImageIO.read(getClass().getResourceAsStream("/enemy/superMario.png"));
            imgLeft  = sheet;
            imgRight = sheet;
            imgDead  = sheet;
        } catch (Exception e) {
            System.err.println("Enemy image not found: " + e.getMessage());
        }
    }

    /** Updates the enemy's state each frame. Handles the Mario movements, the dying
     * shrink animation, and player collision detection.
     *
     * @param player the player to check collisions against
     */
    public void update(Player player) {
        if (dying) {
            // shrink horizontally until gone
            currentWidth -= 3;
            if (currentWidth <= 0) {
                alive = false;
                dying = false;
            }
            return;
        }

        if (!alive) return;

        // bounce between platform edges
        if (movingRight) {
            leftX += SPEED;
            rightX += SPEED;
            if (rightX >= platform.getRightX()) movingRight = false;
        } else {
            leftX -= SPEED;
            rightX -= SPEED;
            if (leftX <= platform.getLeftX()) movingRight = true;
        }

        checkPlayerCollision(player);
    }

    /** Checks whether the player has collided with the current enemy.
     * If the player lands on top of the enemy, the enemy begins its death animation
     * and the player bounces upward (a set default amount). If the player collides 
     * from the side or below, a warning message is printed (once per cooldown 
     * period which is 2 seconds).
     *
     * @param player the player to check collision against
     */
    private void checkPlayerCollision(Player player) {
        if (deathCooldown > 0) {
            deathCooldown--;
            return;
        }

        // player feet coords (bottom of testudo)
        double playerLeft  = player.x - 24;
        double playerRight = player.x + 8;
        double playerTop   = player.y - 40;
        double playerBottom = player.y;

        boolean horizontalOverlap = playerRight > leftX && playerLeft < rightX;

        if (horizontalOverlap) {
            // stomping: player bottom is near the enemy top (landing on it)
            if (playerBottom >= topY - 5 && playerBottom <= topY + 10 && player.velocityY > 0) {
                dying = true;
                player.velocityY = -8; // little bounce after stomp
            }
            // side/body collision: player takes damage
            else if (playerBottom > topY + 10 && playerTop < bottomY) {
                Player.warning();
                Player.healthCount--;
                deathCooldown = 120;
            }
            if (Player.healthCount <= 0) {
                System.out.println("Game Over!");
                System.exit(0);
            }
        }
    }

    /** Returns whether the enemy is still active, either alive or in the middle
     * of its dying animation.
     *
     * @return true if the enemy should still be updated and painted
     */
    public boolean isAlive() {
        return alive || dying;
    }

    /** Paints the enemy to the screen. While dying, the enemy shrinks horizontally
     * from the center until it disappears.
     *
     * @param brush the Graphics context to paint with
     */
    public void paint(Graphics brush) {
        if (!alive && !dying) return;

        if (dying) {
            // draw shrinking rectangle from center
            int drawX = (int)(leftX + (WIDTH - currentWidth) / 2.0);
            if (imgDead != null) {
                brush.drawImage(imgDead, drawX, (int)topY, currentWidth, HEIGHT, null);
            } else {
                brush.setColor(Color.RED);
                brush.fillRect(drawX, (int)topY, currentWidth, HEIGHT);
            }
            return;
        }

        BufferedImage img = movingRight ? imgRight : imgLeft;
        if (img != null) {
            brush.drawImage(img, (int)leftX, (int)topY, WIDTH, HEIGHT, null);
        } else {
            brush.setColor(Color.RED);
            brush.fillRect((int)leftX, (int)topY, WIDTH, HEIGHT);
        }
    }
}