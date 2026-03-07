package camera;

import entity.Player;

public class Camera {
    private int x;
    private int y;
    public Camera(){
        x=0;
        y=0;
    }
    public Camera(int worldX, int worldY){
        this.x= worldX;
        this.y=worldY;
    }
    public int getX(){
        return x;
    }
    public int getY(){
        return y;
    }
    public int getRenderX(int worldX){
        return worldX-x;
    }
    public int getRenderY(int worldY){
        return worldY-y;
    }
    public void update(Player player, int screenWidth, int screenHeight){
        int halfScreenWidth=screenWidth/2;
        int halfScreenHeight = screenHeight/2;
        int playerWorldX= player.x;
        int playerWorldY = player.y;
        int playerScreenX = playerWorldX - this.x;
        
        if(playerScreenX>halfScreenWidth){
            this.x+= playerScreenX-halfScreenWidth;
        }
    }
}
