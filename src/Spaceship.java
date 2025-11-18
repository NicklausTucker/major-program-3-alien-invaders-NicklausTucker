import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import java.io.FileInputStream;
import java.util.Random;

public class Spaceship extends Invader {

    private boolean active = false;
    private double pointValue;

    Random randValue = new Random();

    public Spaceship(ActionPane actionPane){
        try{
            Image image = new Image (new FileInputStream("image/alienspritesheet.png"));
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
    public void setRandomPointValue(){
        Random randomValue = new Random();
        int[] values = {100, 200, 300};
        pointValue = values[randomValue.nextInt(values.length)];

        boolean goRight = randomValue.nextBoolean();

        if (goRight){
            setDirection(0);
            this.setX(0);
        }
        else{
            setDirection(180);
            this.setX(getParentWidth() - 50);
        }

        this.setY(50);
    }

    public void start(){
        this.active = true;
        this.setVisible(true);
    }
}
