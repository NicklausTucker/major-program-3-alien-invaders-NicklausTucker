import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;

import java.io.FileInputStream;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

//Class for GamePane that contains the most amount of code for the project and has the most important updates.
public class GamePane extends BorderPane {
    private Spaceship spaceShip;
    private ActionPane actionPane;
    private CmdCenter cmdCenter;
    private GameTimer gameTimer;
    private TheHord theHord;
    private StatusPane statusPane;
    private ControlPane controlPane;
    private Projectile projectile;

    private final Set<KeyCode> activeKeys = new HashSet<>();

    private int shipSpawnCounter = 0;
    private Alien[][] aliens;

    public GamePane() {

        actionPane = new ActionPane();
        this.setCenter(actionPane);

        statusPane = new StatusPane();
        this.setTop(statusPane);

        controlPane = new ControlPane();
        this.setBottom(controlPane);

        cmdCenter = new CmdCenter(actionPane);
        actionPane.getChildren().add(cmdCenter);

        spaceShip = new Spaceship(actionPane);
        spaceShip.setActive(true);
        actionPane.getChildren().addAll(spaceShip);

        //Crops out image of the alien Sprite from the sprite sheet.
        Image alienSprites = null;
        try {
            alienSprites = new Image(new FileInputStream("images/alienspritesheet.png"));
        } catch (Exception ex) {
            System.err.println("Alien sprites not found!");
        }

        theHord = new TheHord(actionPane, alienSprites);

        controlButtonHandler();

        //Has the code for the key inputs, allowing the player to control the player spaceship object.
        this.setOnKeyPressed(e -> {
            double x = cmdCenter.getX();
            double speed = 10;
            activeKeys.add(e.getCode());

            double cmdCenterWidth = cmdCenter.getBoundsInParent().getWidth();
            double max = actionPane.getPrefWidth() - cmdCenterWidth;

            if (activeKeys.contains(KeyCode.SPACE)) {
                cmdCenter.fireProjectile(actionPane);
            }
            else if (activeKeys.contains(KeyCode.LEFT) && x > 0) {
                cmdCenter.setX(x - speed);
            }
            else if (activeKeys.contains(KeyCode.RIGHT) && x < max) {
                cmdCenter.setX(x + speed);
            }
        });
        this.setOnKeyReleased(event -> activeKeys.remove(event.getCode()));

        //Animation Timer that contains the method names for methods that are constantly changing every frame.
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                updateProjectile();
                updateSpaceship();
                collisionProjectileWithSpaceShip();
            }
        };
        timer.start();
    }

    //Code for the ControlPane that explains what happens when a button is pressed.
    private void controlButtonHandler(){
        controlPane.getStartButton().setOnAction(e -> {
            if (gameTimer == null){
                gameTimer = new GameTimer(this);
            }
            gameTimer.start();
            this.requestFocus();
        });

        controlPane.getRestartButton().setOnAction(e -> {
            if (gameTimer != null){
                gameTimer.stop();
            }

            statusPane.reset();

            cmdCenter.setX(actionPane.getWidth()/ 2);

            spaceShip.setActive(false);
            actionPane.getChildren().remove(spaceShip);
            spaceShip = new  Spaceship(actionPane);
            spaceShip.setActive(false);
            actionPane.getChildren().add(spaceShip);

            shipSpawnCounter = 0;

            gameTimer = new GameTimer(this);
            this.requestFocus();

            Projectile projectile = cmdCenter.getProjectile();
            if (projectile != null) {
                projectile.setActive(false);
                actionPane.getChildren().remove(projectile);
            }
        });

        controlPane.getExitButton().setOnAction(e -> {
           System.exit(0);
        });
    }

    //A method that has the projectile disappear when it hits the spaceship.
    public void collisionProjectileWithSpaceShip() {
        Projectile projectile = cmdCenter.getProjectile();

        if (projectile != null && spaceShip.isActive() && projectile.isActive()){
            if (spaceShip.collisionCheck(projectile)){

                projectile.setActive(false);
                actionPane.getChildren().remove(projectile);

                spaceShip.setActive(false);
                actionPane.getChildren().remove(spaceShip);

                statusPane.addScore(spaceShip.getPointValue());

            }
        }
    }

    //Updates the spaceship every frame.
    public void updateSpaceship() {
        if (spaceShip.isActive()) {
            spaceShip.move();
        }
        else {
            shipSpawnCounter++;
            if (shipSpawnCounter > 300) {
                if (new Random().nextInt(400) == 0){
                    spaceShip.setRandomPointValue();
                    spaceShip.respawn();
                    shipSpawnCounter = 0;
                }
            }
        }
    }


    //Updates the projectile every frame.
    public void updateProjectile() {
        Projectile p = cmdCenter.getProjectile();
        if (p != null && p.isActive()) {
            p.move();
        }
        else if (p != null && !p.isActive()) {
            actionPane.getChildren().remove(p);
        }

        if (p == null || !p.isActive()) {
            return;
        }

        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 11; col++) {
                Alien alien = theHord.getAlien(row, col);

                if (alien != null && alien.isAlive()){
                    if (alien.getBoundsInParent().intersects(p.getBoundsInParent())) {

                        p.setActive(false);
                        actionPane.getChildren().remove(p);

                        alien.destroy();

                        statusPane.addScore(alien.getPointValue());

                        return;
                    }
                }
            }
        }
    }

    //Updates the Hord methods from the Hord class.
    public void updateHord() {
        theHord.update();
        theHord.animation();
    }

    public void requestFocusForGame(){
        this.requestFocus();
    }

    public void addGameObject(GameObject go){

    }
}
