import javafx.scene.image.Image;

public class TheHord extends ActionPane{
    private Alien[][] aliens;
    private double direction;
    private double lastDirection;
    private int numLiving;
    private boolean atEdge;
    private ActionPane actionPane;
    private Image alienSprites;

    public TheHord(){

    }
    public void move(){}

    private void initTheHord(){

    }

    public void resetTheHord(){

    }

    public void changeDirection(){

    }

    public Alien getAlien(int row, int col){
        return aliens[row][col];
    }
}
