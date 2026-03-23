package camera;

import entity.Player;

/**
 * Manages the game's 2D camera, tracking the player horizontally and
 * translating world coordinates to screen coordinates.
 * 
 * @author Sophia Cheng (camera tracking logic)
 */

public class Camera {
    private int x;
    private int y;

    /** Constructs a Camera starting at the world origin. */
    public Camera(){
        x=0;
        y=0;
    }

    /** 
     * Constructs a Camera at the given world position.
     *
     * @param worldX initial x offset
     * @param worldY initial y offset
     */
    public Camera(int worldX, int worldY){
        this.x= worldX;
        this.y=worldY;
    }

    /**
     * @return the camera's current x offset in world space
     */
    public int getX(){
        return x;
    }

    /**
     * @return the camera's current y offset in world space
     */
    public int getY(){
        return y;
    }

    /**
     * Converts a world x coordinate to a screen x coordinate.
     *
     * @param worldX the x position in world space
     * @return the corresponding x position on screen
     */
    public int getRenderX(int worldX){
        return worldX-x;
    }

    /**
     * Converts a world y coordinate to a screen y coordinate.
     *
     * @param worldY the y position in world space
     * @return the corresponding y position on screen
     */
    public int getRenderY(int worldY){
        return worldY-y;
    }

    /**
     * Updates the camera to follow the player, scrolling right once the
     * player passes the center of the screen. Sets the camera so it
     * never scrolls past the right edge of the world.
     *
     * @param player       the player to follow
     * @param screenWidth  the width of the game window
     * @param screenHeight the height of the game window (unused, reserved for vertical scrolling)
     */
    public void update(Player player, int screenWidth, int screenHeight){
        int halfScreenWidth=screenWidth/2;
        int playerWorldX= player.x;
        int playerScreenX = playerWorldX - this.x;
        
        if(playerScreenX>halfScreenWidth){
            this.x+= playerScreenX-halfScreenWidth;
        }
        // Don't let the camera go past the world end (right edge of view = WORLD_MAX_X)
        int maxCameraX = Player.WORLD_MAX_X - screenWidth+5;
        this.x = Math.min(this.x, Math.max(0, maxCameraX));
    }
}
