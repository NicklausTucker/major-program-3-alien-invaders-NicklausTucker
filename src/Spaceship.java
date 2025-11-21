import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import java.io.FileInputStream;
import java.util.Random;

public class Spaceship extends Invader {

    private boolean active = false;
    private int pointValue;

    private ActionPane actionPane;

    private int east = 0;
    private int west = 180;
    private int north = 270;
    private int south = 90;

    public Spaceship(ActionPane actionPane){
        this.actionPane = actionPane;
        setParentHeight(actionPane.getPrefHeight());
        setParentWidth(actionPane.getPrefWidth());

        try{
            Image image = new Image (new FileInputStream("images/alienspritesheet.png"));
            this.setImage(image);
        }
        catch (java.io.FileNotFoundException ex){
            System.err.println(ex.getMessage());
            System.exit(-1);
        }

        Rectangle2D viewportRect = new Rectangle2D(438, 16, 38, 49 );

        this.setScaleX(1.5);
        this.setScaleY(1.5);
        this.setViewport(viewportRect);

        setParentWidth(actionPane.getPrefWidth());
        setParentHeight(actionPane.getPrefHeight());

        this.setSpeed(3);
        this.setVisible(true);
    }

    public boolean isActive() {
        return active;
    }

    public int getPointValue(){
        return pointValue;
    }

    public void setActive(boolean active){
        this.active = active;
        this.setVisible(active);
    }

    public void setRandomPointValue(){
        Random randomValue = new Random();
        int[] values = {100, 200, 300};
        pointValue = values[randomValue.nextInt(values.length)];

        double shipWidth = this.getBoundsInParent().getWidth() * 1.5;

        boolean goRight = randomValue.nextBoolean();

        if (goRight){
            setDirection(0);
            this.setX(0);
        }
        else{
            setDirection(180);
            this.setX(getParentWidth());
        }

        this.setY(50);
    }

    public void move(){
        double newX = getX() + getSpeed() + Math.cos(Math.toRadians(getDirection()));
        this.setX(newX);

        double width = this.getBoundsInParent().getWidth();

        if (getDirection() == east && newX > getParentWidth()) {
            this.setActive(false);
        }
        else if (getDirection() == west && newX < -width) {
            this.setActive(false);
        }
    }

    public boolean collisionCheck(Projectile projectile) {
        if (!this.active) {
            return this.getBoundsInParent().intersects(this.getBoundsInParent());
        }
        return false;
    }

    public void respawn(){
        this.setActive(true);
        this.setDirection(0);
        this.setX(-50);
        this.setY(50);
    }
}
