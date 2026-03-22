package entity;

import game.Platform;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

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
                deathCooldown = 120;
            }
        }
    }

    public boolean isAlive() {
        return alive || dying;
    }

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