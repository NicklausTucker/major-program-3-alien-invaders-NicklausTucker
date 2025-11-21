import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;

public class TheHord {
    private Alien[][] aliens = new Alien[5][11];
    private double direction;
    private double lastDirection;
    private int numLiving;
    private boolean atEdge;

    private ActionPane actionPane;
    private Image sprites;

    private GridPane grid = new GridPane();

    public TheHord (ActionPane actionPane, Image sprites){
        this.actionPane = actionPane;
        this.sprites = sprites;

        resetTheHord();
        initTheHord();
        actionPane.getChildren().add(grid);
    }

    private void initTheHord(){
        numLiving = 55;

        for (int row = 0; row < 5; row++) {

            int alienType = (row == 0) ? 2 :
                    (row <= 2) ? 1 : 0;

            for (int col = 0; col < 11; col++) {

                Alien alien = new Alien(actionPane, sprites, alienType, 0, 0);

                aliens[row][col] = alien;

                // Place alien in the grid
                grid.add(alien, col, row);
            }
        }
    }

    public void resetTheHord(){
        direction = 1;
        atEdge = false;
    }

    public void changeDirection(){
        direction = -direction;
    }

    public Alien getAlien(int row, int col){
        return aliens[row][col];
    }

    //Getter and setter methods
    public double getDirection(){
        return direction;
    }

    public void setDirection(double direction){
        this.direction = direction;
    }

    public double getLastDirection(){
        return lastDirection;
    }

    public void setLastDirection(double lastDirection){
        this.lastDirection = lastDirection;
    }

    public int getNumLiving(){
        return numLiving;
    }
    public void setNumLiving(int numLiving){
        this.numLiving = numLiving;
    }

    public boolean isAtEdge(){
        return atEdge;
    }
    public void setAtEdge(boolean atEdge){
        this.atEdge = atEdge;
    }

    public ActionPane getActionPane(){
        return actionPane;
    }
    public void setActionPane(ActionPane actionPane){
        this.actionPane = actionPane;
    }

    public Image  getSprites() {
        return sprites;
    }
    public void setAlienSprites(Image sprites) {
        this.sprites = sprites;
    }

    //End of getter and setter methods
}
