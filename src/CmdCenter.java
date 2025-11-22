import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;

import java.io.FileInputStream;

public class CmdCenter extends GameObject {
    private Projectile projectile;


    public CmdCenter(ActionPane actionPane) {

        //Crops out a specific image area from the png and sets it as the player object.
        try {
            Image image = new Image(new FileInputStream("images/alienspritesheet.png"));
            this.setImage(image);
        } catch (java.io.FileNotFoundException ex) {
            System.err.println(ex.getMessage());
            System.exit(-1);
        }

        Rectangle2D viewportRect = new Rectangle2D(217, 16, 21, 15);

        this.setScaleX(1.5);
        this.setScaleY(1.5);

        this.setViewport(viewportRect);

        setParentWidth(actionPane.getPrefWidth());
        setParentHeight(actionPane.getPrefHeight());

        this.setX(getParentWidth() / 2);
        this.setY(getParentHeight() - 30);
    }

    //The method used to fire the projectile from the CmdCenter
    public void fireProjectile(ActionPane actionPane) {
        if (projectile == null || !projectile.isActive()) {
            double startX = this.getX() + this.getBoundsInParent().getWidth() / 2;
            double startY = this.getY() + this.getSpeed();

            projectile = new Projectile(startX, startY);
            actionPane.getChildren().add(projectile);
        }
    }

    public Projectile getProjectile() {
        return projectile;
    }

    public void move(){

    }
}
