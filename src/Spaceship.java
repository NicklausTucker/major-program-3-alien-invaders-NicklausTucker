import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import java.io.FileInputStream;
import java.util.Random;

//Class for the spaceship and it's speed and movement
public class Spaceship extends Invader implements Movable {

    private boolean active = false;
    private ActionPane actionPane;

    private int east = 0;
    private int west = 180;

    public Spaceship(ActionPane actionPane) {
        this.actionPane = actionPane;
        loadImage();
        setInitialPosition();
        setSpeed(3);
    }

    //sets up the initial position when the game starts
    public void setInitialPosition() {
        setX(actionPane.getPrefWidth());
        setY(20);
        setDirection(west);
    }

    //Code for the spaceship when it respawns
    public void respawn(){
        Random rand = new Random();
        int side = rand.nextInt(4);

        if (side == 0){
            setX(actionPane.getPrefWidth());
            setDirection(west);
        }
        else{
            setX(0);
            setDirection(east);
        }

        setY(20);
        setActive(true);
    }

    //Code that loads up the image of the Spaceship, taking a portion from the sprite sheet.
    private void loadImage(){
        try{
            Image sprites = new Image (new FileInputStream("images/alienspritesheet.png"));
            this.setImage(sprites);

            this.setViewport(new Rectangle2D(171, 13, 31, 15));
            this.setScaleX(1.5);
            this.setScaleY(1.5);
        }
        catch (java.io.FileNotFoundException ex){
            System.out.println("No spaceship!");
        }
    }

    public void setActive(boolean active){
        this.active = active;
        this.setVisible(active);
    }

    public boolean isActive() {
        return active;
    }

    //Random point value when it gets killed.
    public void setRandomPointValue(){
        int[] vals = {100, 200, 300};
        setPointValue(vals[new Random().nextInt(vals.length)]);

    }

    //Sets the movement of the object which goes back-and-fourth on top of screen.
    public void move(){
        if (!active) return;
        double x = getSpeed() * Math.cos(Math.toRadians(getDirection()));
        setX(getX() + x);

        if (getX() < -50 || getX() > actionPane.getPrefWidth() + 50) {
            active = false;
        }
    }

    //Checks for collision when it hits the projectile, causing both to disappear.
    public boolean collisionCheck(Projectile projectile) {
        return this.getBoundsInParent().intersects(projectile.getBoundsInParent());
    }
}
