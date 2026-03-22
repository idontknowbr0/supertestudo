package entity;

import game.Collidable;
import game.KeyHandler;
import game.LuckyBlock;
import game.Platform;
import game.Point;
import game.Polygon;
import game.SuperTestudo;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;


public class Player extends Entity implements Collidable {
    SuperTestudo gp;
    KeyHandler keyH;
    public static final int WORLD_MAX_X = 2000;
    private static int world_min_x = 0;
    public static int coinCount=0;
    public static boolean superJump;
    public static long superJumpEndTime;
    public static final long SUPER_JUMP_DURATION_MS = 1500; 
    public Player(SuperTestudo gp, KeyHandler keyH){
        this.gp = gp;
        this.keyH = keyH;
        setDefaultValues();
        getPlayerImage();
    }
    public void setDefaultValues(){
        x = 40;
        y = 400;
        isGrounded = false;
        speed = 4;
        direction = "normal";
        velocityY = 0;
        superJump=false;
    }
    public int getY(){
        
        return y;
    }
    private static double GRAVITY = 0.6;
    private static final double JUMP_FORCE = -14;
    public void update(Graphics brush, Platform[] platforms, Platform[] luckyBlocks){
        int groundY = gp.getGameHeight() - 200; //48
        isGrounded = false;
        long now = System.currentTimeMillis();
        if (superJump && now >= superJumpEndTime) {
            superJump = false;
        }
        GRAVITY = superJump ? .4 : .6;
        speed = superJump ? 6 : 4;
        if (y >= groundY) {
            y = groundY;
            velocityY = 0;
            isGrounded = true;
            if (keyH.upJustPressed) {
                velocityY = JUMP_FORCE;
                isGrounded = false;
            }
        }
        velocityY += GRAVITY;
        y += (int) velocityY;

        if (platforms != null) {
        for (Platform p : platforms) {
            if (p == null) continue;
            
            Polygon poly = p.getPolygon();

            //this checks Testudo's left and right edges against the platform's edges (weird logic that was causing bro to fall off early)
            double myLeft = x - 25;  
            double myRight = x;

            if (myRight > p.getLeftX() && myLeft < p.getRightX()) {
                if (velocityY >= 0 && y >= p.getTopY() && y <= p.getTopY() + 20) {
                    onCollision(poly);
                    isGrounded = true; 
                    if (keyH.upJustPressed) {
                        velocityY = JUMP_FORCE;
                        isGrounded = false;
                    }
                    break;
                }
            }
        }
    }
    if (luckyBlocks != null) {
        Point[] playerShape = {
            new Point(0, 0),
            new Point(40, 0),
            new Point(40, 40),
            new Point(0, 40)
        };
        Polygon playerPoly = new Polygon(playerShape, new Point(x - 20, y - 40), 0);

        for (Platform p : luckyBlocks) {
            if (p == null) continue;

            if (p instanceof LuckyBlock) {
                LuckyBlock lb = (LuckyBlock) p;
                lb.update(this);

                // coin vs. player collision
                if (lb.coinCollidesWith(playerPoly)) {
                    System.out.println("PICKED UP COIN");
                    lb.onCollision();
                    
                }
            }

            double myLeft = x - 25;
            double myRight = x;
            double myHead = y - 40;

            if (myRight > p.getLeftX() && myLeft < p.getRightX()) {
            
                //head hitting the bottom of the block logic
                double blockBottom = p.getTopY() + p.getPlatformHeight();
                if (velocityY < 0 && myHead <= blockBottom && myHead >= blockBottom - 10) {
                    
                    // Trigger the rotation if it's a LuckyBlock
                    if (p instanceof LuckyBlock) {
                        ((LuckyBlock) p).hit(this);
                    }

                    // Make Testudo bounce back down
                    y = (int)blockBottom + 41;
                    velocityY = 2;
                    break;
                }

                if (velocityY >= 0 && y >= p.getTopY() && y <= p.getTopY() + 20) {
                    onCollision(p.getPolygon());
                    isGrounded = true;
                    if (keyH.upJustPressed) {
                        velocityY = JUMP_FORCE;
                        isGrounded = false;
                    }
                    break;
                }
            }
        }
    }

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
        int cameraLeft = gp.getCamera().getX();
        x = Math.max(cameraLeft+40, Math.min(x, WORLD_MAX_X));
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

    @Override
    public boolean collides(Polygon other) {
        Point[] myPoints = {
            new game.Point(x - 20, y - 40), 
            new game.Point(x + 20, y - 40),
            new game.Point(x + 20, y),
            new game.Point(x - 20, y) 
        };

        for (game.Point p : myPoints) {
            if (other.contains(p)) return true;
        }
        return false;
    }

    @Override
    public void onCollision(Polygon other) {
        if (velocityY >= 0) { 
            this.y = (int)other.position.y; 
            this.velocityY = 0;
        }
    }

    public static void warning() {
        System.out.println("Testudo needs to jump on top of the enemy to defeat it!");
    }

    public void paint(Graphics brush){
        brush.drawString("Coins picked up: "+coinCount,gp.getCamera().getX()+5,gp.getCamera().getY()+10);
        if (superJump) {
            brush.drawString("Boost Activated!",gp.getCamera().getX()+5,gp.getCamera().getY()+25);
        }
        
        BufferedImage image = null;
        //boolean inAir = y < gp.getGameHeight() - 200;
        boolean inAir = !isGrounded;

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
    }
}
