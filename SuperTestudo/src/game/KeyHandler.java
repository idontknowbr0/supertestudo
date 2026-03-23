package game;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Tracks the current state of keyboard input for the game.
 * Stores boolean valuues for each relevant and used key so that 
 * other classes (like Player) can pull input info for each frame 
 * without directly handling key events themselves.
 *
 * The actual key event logic is implemented as an anonymous subclass
 * in Game.java, which overrides the empty methods here.
 *
 * @author Sophia Cheng
 */

public class KeyHandler implements KeyListener {
    public boolean upPressed, downPressed, leftPressed, rightPressed;
    public boolean upJustPressed;
    public boolean leftJustPressed;

    @Override public void keyPressed(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}
}