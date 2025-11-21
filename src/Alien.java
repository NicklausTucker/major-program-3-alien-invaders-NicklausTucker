import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;

import java.io.FileInputStream;

public class Alien extends Invader implements Movable{
    private Image sprites;
    private int alienType;
    private Rectangle2D[] viewportRects;
    private int currentImage;
    private ActionPane actionPane;
    private boolean alive;

    public Alien(ActionPane actionPane, Image sprites, int alienType, double x, double y) {
        this.actionPane = actionPane;
        this.setImage(sprites);
        this.alienType = alienType;

        this.setImage(sprites);

        viewportRects = new Rectangle2D[2];

        this.setScaleX(1.5);
        this.setScaleY(1.5);

        if (alienType == 0) {
            viewportRects[0] = new Rectangle2D(0, 16, 24, 16);
            viewportRects[1] = new Rectangle2D(24, 16, 24, 16);
            setPointValue(5);
        } else if (alienType == 1) {
            viewportRects[0] = new Rectangle2D(0, 32, 24, 16);
            viewportRects[1] = new Rectangle2D(24, 32, 24, 16);
            setPointValue(10);
        } else {
            viewportRects[0] = new Rectangle2D(0, 48, 24, 16);
            viewportRects[1] = new Rectangle2D(24, 48, 24, 16);
            setPointValue(15);
        }

        setSpeed(3);

        setScaleX(1);
        setScaleY(1);

        setX(x);
        setY(y);

        currentImage = 0;

        this.setViewport(viewportRects[0]);

        alive = true;
    }

    @Override
    public void move(){
        if (alive) {
            double newX = this.getX() + getSpeed() * Math.cos(Math.toRadians(getDirection()));
            this.setX(newX);
        }
    }

    public void toggleImage(){
        if (alive) {
            currentImage = 1 - currentImage;
            setViewport(viewportRects[currentImage]);
        }
    }

    public void destroy(){
        alive = false;
        this.setVisible(false);
    }

    public boolean isAlive(){
        return alive;
    }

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
}
