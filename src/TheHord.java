import javafx.scene.image.Image;

//The class for the Hord.
public class TheHord {
    private Alien[][] aliens = new Alien[5][11];
    private double direction;
    private double lastDirection;
    private int numLiving;
    private boolean atEdge = false;

    private int animationCounter = 0;

    private ActionPane actionPane;
    private Image sprites;

    public TheHord (ActionPane actionPane, Image sprites){
        this.setActionPane(actionPane);
        this.setSprites(sprites);

        resetTheHord();
        initTheHord();
        changeDirection();
    }

    //Sets up the rows and columns for the Hordes on the Action Pane.
    private void initTheHord(){
        double startX = 50;
        double startY = 50;

        for (int row = 0; row < 5; row++) {

            int alienType;
            if (row == 0) {
                alienType = 2;
            }
            else if (row <= 2) {
                alienType = 1;
            }
            else {
                alienType = 0;
            }

            double x = startX;

            for (int col = 0; col < 11; col++) {

                Alien alien = new Alien(getActionPane(), getSprites(), alienType, x, startY);

                getAliens()[row][col] = alien;

                x+=40;
            }
            startY += 40;
        }
    }

    //Resets the Horde after the game is reset.
    public void resetTheHord(){
        setDirection(1);
        setAtEdge(false);
    }

    //Changes the direction of the Horde movement
    public void changeDirection(){
        setDirection((getDirection() + 1) % 2);
    }

    //Uses an alien from the alien class and places it into the Horde.
    public Alien getAlien(int row, int col) {
        return getAliens()[row][col];
    }

    //Updates the Horde in real time.
    public void update(){
        boolean hitEdge = false;

        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 11; col++) {
                Alien alien = getAliens()[row][col];
                if (alien != null && alien.isActive()) {
                    double rightSide = alien.getX() + alien.getBoundsInParent().getWidth();
                    if (alien.getX() <= 0 || rightSide >= getActionPane().getWidth()) {
                        hitEdge = true;
                    }
                }
            }
        }

        if (hitEdge) {
            setDirection(-getDirection());

            for (int row = 0; row < 5; row++) {
                for (int col = 0; col < 11; col++) {
                    Alien alien = getAliens()[row][col];
                    if (alien != null && alien.isActive()) {
                        alien.setY(alien.getY() + 15);
                    }
                }
            }
        }

        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 11; col++) {
                Alien alien = getAliens()[row][col];
                if (alien != null && alien.isActive()) {
                    alien.setDirection(getDirection());
                    alien.move();
                }
            }
        }
    }

    //Sets up animation counter.
    public void animation(){
        setAnimationCounter(getAnimationCounter() + 1);

        if (getAnimationCounter() > 20){
            setAnimationCounter(0);
            for (int row = 0; row < 5; row++) {
                for (int col = 0; col < 11; col++) {
                    Alien a = getAliens()[row][col];
                    if (a != null && a.isActive()) {
                        a.toggleImage();
                    }
                }
            }
        }
    }

    //Getters and setters
    public Alien[][] getAliens() {
        return aliens;
    }

    public void setAliens(Alien[][] aliens) {
        this.aliens = aliens;
    }

    public double getDirection() {
        return direction;
    }

    public void setDirection(double direction) {
        this.direction = direction;
    }

    public double getLastDirection() {
        return lastDirection;
    }

    public void setLastDirection(double lastDirection) {
        this.lastDirection = lastDirection;
    }

    public int getNumLiving() {
        return numLiving;
    }

    public void setNumLiving(int numLiving) {
        this.numLiving = numLiving;
    }

    public boolean isAtEdge() {
        return atEdge;
    }

    public void setAtEdge(boolean atEdge) {
        this.atEdge = atEdge;
    }

    public int getAnimationCounter() {
        return animationCounter;
    }

    public void setAnimationCounter(int animationCounter) {
        this.animationCounter = animationCounter;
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
