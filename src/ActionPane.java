import javafx.scene.layout.Pane;

//Sets the background and visual pane for the entire project.
public class ActionPane extends Pane {
    public ActionPane(){
        this.setPrefSize(500, 600);
        this.setStyle("-fx-background-color: black;");
    }
}