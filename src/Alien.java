import javafx.geometry.Rectangle2D;

public class Alien extends Invader{
    private int alienType;
    private Rectangle2D[] viewportRects;
    private int currentImage;
    private ActionPane actionPane;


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

    public Alien(int alienType, Rectangle2D[] viewportRects,  int currentImage, ActionPane actionPane) {
        this.alienType = alienType;
        this.viewportRects = viewportRects;
        this.currentImage = currentImage;
        this.actionPane = actionPane;
    }

    public void move(){

    }
}
