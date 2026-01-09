package h2;

public class Feld {
    private boolean boese;
    private char direction;

    public void setBoese(boolean boese) {
        this.boese = boese;
    }

    public void setDirection(char direction) {
        this.direction = direction;
    }

    public char getDirection() {
        return direction;
    }

    public boolean isBoese() {
        return boese;
    }

    public Feld(boolean boese, char direction){
        this.boese = boese;
        this.direction = direction;
    }
}
