import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

//Class controls the projectile movement and it's design.
public class Projectile extends Rectangle {
    private boolean active = true;
    private double speed = 8;
    private double direction = 270;

    //Sets up the color for the projectile
    public Projectile(double startX, double startY) {
        super(3, 10, Color.YELLOW);
        this.setX(startX);
        this.setY(startY);
    }

    //Projectile moves straight forward from the ship when shot.
    public void move() {
        double newX = this.getX() + getSpeed() * Math.cos(Math.toRadians(this.getDirection()));
        double newY = this.getY() + getSpeed() * Math.sin(Math.toRadians(this.getDirection()));

        this.setX(newX);
        this.setY(newY);

        if (getY() < -20) {
            active = false;
        }
    }

    //Getter and setter methods
    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getDirection() {
        return direction;
    }

    public void setDirection(double direction) {
        this.direction = direction;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
