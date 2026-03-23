package game;

/** interface for anything that collides between two Polygons, like the 
 * player and platforms. Player implements this, and platforms can be checked 
 * for collision with the player or the lucky blocks. Later on we can use it for 
 * checking collision with enemies and stuff, but for now we just need it for 
 * the player and platforms. 
 
 * @author Aanchal Puri (collision logic)
 */

public interface Collidable {
    /* Checks whether this element has collided with another Polygon.
     *
     * @param other: the other Polygon to check collision against
     * @return true if the two polygons are intersecting/colliding, false otherwise
     */
    boolean collides(Polygon other);

    /* Defines what happens when a collision occurs with another Polygon (a platform, enemy, lucky block)
     * @param other: the Polygon this element has collided with
     */
    void onCollision(Polygon other);
}
