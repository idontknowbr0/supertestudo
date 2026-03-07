package entity;

import game.KeyHandler;
import game.SuperTestudo;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
public class Player extends Entity{
    SuperTestudo gp;
    KeyHandler keyH;
    public static final int WORLD_MAX_X = 2000;
    private static int world_min_x = 0;
    public Player(SuperTestudo gp, KeyHandler keyH){
        this.gp = gp;
        this.keyH = keyH;
        setDefaultValues();
        getPlayerImage();
    }
    public void setDefaultValues(){
        x = 40;
        y = 400;
        speed = 4;
        direction = "normal";
        velocityY = 0;
    }
    private static final double GRAVITY = 0.6;
    private static final double JUMP_FORCE = -14;

    public void update(Graphics brush){
        int groundY = gp.getGameHeight() - 200; //48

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
            facingLeft = true;
            x -= speed;
        } else if (keyH.rightPressed) {
            direction = "right";
            facingLeft = false;
            x += speed;
            world_min_x=x;
        } else {
            if(keyH.leftJustPressed){
                direction = "normalLeft";
            } else {
                direction = "normal";
            }
        }
        
        x = Math.max(gp.getCamera().getX()+40, Math.min(x, WORLD_MAX_X));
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
            System.err.println("Image not found");
        }
    }
    public void paint(Graphics brush){
        BufferedImage image = null;
        boolean inAir = y < gp.getGameHeight() - 200;

        if (inAir) {
            image = facingLeft ? jumpLeft : jump;
        } else if (direction.equals("right")) {
            keyH.leftJustPressed = false;
            image = walk;
        } else if (direction.equals("left")) {
            image = walkLeft;
        } else if(direction.equals("normal")){
            image = normal;
        } else if(direction.equals("normalLeft")){
            image = normalLeft;
            
        }

        if (image != null) {
            brush.drawImage(image, x-40, y-40, 48, 48, null);
        } else {
            brush.setColor(Color.orange);
            brush.fillRect(x, y, 48, 48);
        }
        // System.out.println("value X: "+x);
        // System.out.println("value Y: "+y);
    }
}
