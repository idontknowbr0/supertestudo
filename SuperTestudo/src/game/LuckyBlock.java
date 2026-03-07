package game;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class LuckyBlock extends Platform{
    //makes u immune for 10 seconds, needs to be able to collide,
    private static final int platformWidth=35;
    private static final int platformHeight=35;

    public LuckyBlock(int x, int y){
        super(x, y, platformWidth, platformHeight, Color.YELLOW);
    }

    @Override
    public void paint(Graphics brush) {
        super.paint(brush);
        brush.setColor(Color.BLACK);
        
        int centerX = (int) (position.x + getPlatformWidth() / 2);
        int centerY = (int) (position.y + getPlatformHeight() / 2);
        
        Font prev = brush.getFont();
        Font qFont = new Font(Font.SANS_SERIF, Font.BOLD, 24);
        brush.setFont(qFont);
        
        Graphics2D g2 = (Graphics2D) brush;
        int w = g2.getFontMetrics(qFont).stringWidth("?");
        int h = g2.getFontMetrics(qFont).getAscent();
        brush.drawString("?", centerX - w / 2, centerY + h / 2);
        brush.setFont(prev);
    }
}
