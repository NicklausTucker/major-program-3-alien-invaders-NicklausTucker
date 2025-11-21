public abstract class Invader extends GameObject{
    private int pointValue;

    public Invader(){
        super();
    }

    public int getPointValue() {
        return pointValue;
    }

    public void setPointValue(int pointValue) {
        this.pointValue = pointValue;
    }

    @Override
    public abstract void move();
}
