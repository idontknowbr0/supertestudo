package entity;

import game.KeyHandler;
import game.SuperTestudo;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
public class Player extends Entity{
    SuperTestudo gp;
    KeyHandler keyH;
    public Player(SuperTestudo gp, KeyHandler keyH){
        this.gp = gp;
        this.keyH = keyH;
        setDefaultValues();
        getPlayerImage();
    }
    public void setDefaultValues(){
        x = 100;
        y = 100;
        speed = 4;
        direction = "normal";
        velocityY = 0;
    }
    private static final double GRAVITY = 0.6;
    private static final double JUMP_FORCE = -14;

    public void update(Graphics brush){
        int groundY = gp.getGameHeight() - 48;

        if (y >= groundY) {
            y = groundY;
            velocityY = 0;
            if (keyH.upJustPressed) {
                velocityY = JUMP_FORCE;
            }
        }
        velocityY += GRAVITY;
        y += (int) velocityY;

        if (keyH.leftPressed) {
            direction = "left";
            x -= speed;
        } else if (keyH.rightPressed) {
            direction = "right";
            x += speed;
        } else {
            direction = "normal";
        }
    }
    public void getPlayerImage(){
        try {
            jump = ImageIO.read(getClass().getResourceAsStream("/player/testudoJump.png"));
            jumpLeft = ImageIO.read(getClass().getResourceAsStream("/player/testudoJumpLeft.png"));
            normal = ImageIO.read(getClass().getResourceAsStream("/player/testudoNormal.png"));
            normalLeft = ImageIO.read(getClass().getResourceAsStream("/player/testudoNormalLeft.png"));
            downLeft = ImageIO.read(getClass().getResourceAsStream("/player/testudoDownLeft.png"));
            duck = ImageIO.read(getClass().getResourceAsStream("/player/testudoDuck.png"));
            walk = ImageIO.read(getClass().getResourceAsStream("/player/testudoWalk.png"));
            walkLeft = ImageIO.read(getClass().getResourceAsStream("/player/testudoWalkLeft.png"));


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void paint(Graphics g2){
        BufferedImage image = null;
        boolean inAir = y < gp.getGameHeight() - 48;

        if (inAir) {
            image = direction.equals("left") ? jumpLeft : jump;
        } else if (direction.equals("right")) {
            image = walk;
        } else if (direction.equals("left")) {
            image = walkLeft;
        } else {
            image = normal;
        }

        if (image != null) {
            g2.drawImage(image, x-40, y-40, 48, 48, null);
        } else {
            g2.setColor(Color.orange);
            g2.fillRect(x, y, 48, 48);
        }
    }
}
