//Class for Invader which extends the game object and creates the point value object
public abstract class Invader extends GameObject{
    private int pointValue;

    public Invader(){
    }

    //Getter and setter
    public int getPointValue() {
        return pointValue;
    }

    public void setPointValue(int pointValue) {
        this.pointValue = pointValue;
    }
}
