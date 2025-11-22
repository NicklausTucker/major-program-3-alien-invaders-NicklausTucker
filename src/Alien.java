import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;

//The alien class holds data for the aliens.
public class Alien extends Invader{
    private Image sprites;
    private int alienType;
    private Rectangle2D[] viewportRects;
    private int currentImage;
    private ActionPane actionPane;

    private boolean alive = true;

    public Alien(ActionPane actionPane, Image sprites, int alienType, double x, double y) {
        this.alienType = alienType;

        if (alienType == 0){
            setPointValue(5);
        }
        else if (alienType == 1){
            setPointValue(10);
        }
        else{
            setPointValue(15);
        }

        this.setImage(sprites);

        if (alienType == 0) {
            this.setViewport(new Rectangle2D(0, 16, 24, 16));
        } else if (alienType == 1) {
            this.setViewport(new Rectangle2D(0, 32, 24, 16));
        } else {
            this.setViewport(new Rectangle2D(0, 48, 24, 16));
        }

        this.setX(x);
        this.setY(y);

        this.setScaleX(1.5);
        this.setScaleY(1.5);

        actionPane.getChildren().add(this);
    }

    //Getter and setter methods
    public int getAlienType() {
        return alienType;
    }

    public void setAlienType(int alienType) {
        this.alienType = alienType;
    }

    public Rectangle2D[] getViewportRects() {
        return viewportRects;
    }

    public void setViewportRects(Rectangle2D[] viewportRects) {
        this.viewportRects = viewportRects;
    }

    public int getCurrentImage() {
        return currentImage;
    }

    public void setCurrentImage(int currentImage) {
        this.currentImage = currentImage;
    }

    public ActionPane getActionPane() {
        return actionPane;
    }

    public void setActionPane(ActionPane actionPane) {
        this.actionPane = actionPane;
    }

    public Image getSprites() {
        return sprites;
    }

    public void setSprites(Image sprites) {
        this.sprites = sprites;
    }

    //Returns the alive statement
    public boolean isActive() {
        return alive;
    }

    //When destroyed, the alien is no longer alive and not visible.
    public void destroy(){
        alive = false;
        this.setVisible(false);
    }

    //Toggles the animation frames for the aliens.
    public void toggleImage(){
        currentImage = 1 - currentImage;
        setViewport(viewportRects[currentImage]);
    }

    //Just like "isActive", it returns the alive statement.
    public boolean isAlive(){
        return alive;
    }


    public void move(){

    }

}
