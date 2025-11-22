import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

//Class for GameObject containing objects for the direction, speed, parent width, and parent height, which are all used in several ways in other classes.
public abstract class GameObject extends ImageView implements Movable{
    private double direction;
    private double speed;
    private double parentWidth;
    private double parentHeight;

    public GameObject(){}

    public GameObject(double direction, double speed, double parentWidth, double parentHeight){
        this.direction = direction;
        this.speed = speed;
        this.parentWidth = parentWidth;
        this.parentHeight = parentHeight;
    }

    //Getter and Setter methods start
    public double getDirection() {
        return direction;
    }

    public void setDirection(double direction) {
        this.direction = direction;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getParentWidth() {
        return parentWidth;
    }

    public void setParentWidth(double parentWidth) {
        this.parentWidth = parentWidth;
    }

    public double getParentHeight() {
        return parentHeight;
    }

    public void setParentHeight(double parentHeight) {
        this.parentHeight = parentHeight;
    }
    //Getter and setter methods stop.
}
