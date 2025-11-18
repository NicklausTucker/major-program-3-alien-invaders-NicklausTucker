import javafx.animation.AnimationTimer;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import java.util.HashSet;
import java.util.Set;

public class GamePane extends BorderPane {
    private Spaceship spaceship;

    private ActionPane actionPane;
    private CmdCenter cmdCenter;
    private final Set<KeyCode> activeKeys = new HashSet<>();

    public GamePane() {
        actionPane = new ActionPane();
        cmdCenter = new CmdCenter(actionPane);
        actionPane.getChildren().add(cmdCenter);
        this.setCenter(actionPane);

        this.setOnKeyPressed(e -> {
            double x = cmdCenter.getX();
            double speed = 10;
            activeKeys.add(e.getCode());

            if (activeKeys.contains(KeyCode.SPACE)) {
                cmdCenter.fireProjectile(actionPane);
            }
            else if (activeKeys.contains(KeyCode.LEFT) && x > 0) {
                cmdCenter.setX(x - speed);
            }
            else if (activeKeys.contains(KeyCode.RIGHT) && x + 40 < actionPane.getPrefWidth()) {
                cmdCenter.setX(x + speed);
            }
        });
        this.setOnKeyReleased(event -> activeKeys.remove(event.getCode()));

        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                updateProjectile();
                requestFocusForGame();
            }
        };
        timer.start();
    }


    private void updateProjectile() {
        Projectile p = cmdCenter.getProjectile();
        if (p != null && p.isActive()) {
            p.move();
        }
        else if (p != null && !p.isActive()) {
            actionPane.getChildren().remove(p);
        }
    }

    public void addGameObject(GameObject go){

    }

    public void requestFocusForGame() {

    }
}
