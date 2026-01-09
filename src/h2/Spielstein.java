package h2;

public class Spielstein {
    private int currentRow;
    private int currentCol;
    private Spielbrett brett;

    public int getCurrentRow() {
        return currentRow;
    }

    public int getCurrentCol() {
        return currentCol;
    }

    public Spielbrett getBrett() {
        return brett;
    }

    public void setCurrentRow(int currentRow) {
        this.currentRow = currentRow;
    }

    public void setCurrentCol(int currentCol) {
        this.currentCol = currentCol;
    }

    public void setBrett(Spielbrett brett) {
        this.brett = brett;
    }

    public Spielstein(Spielbrett brett, int indexRow, int indexCol){
        this.currentRow = indexRow;
        this.currentCol = indexCol;
        this.brett = brett;
    }

    private boolean movesOut(){
        Feld feld = brett.getBrett()[currentRow][currentCol];
        char dir = feld.getDirection();
        int dim = brett.getDim();

        if(dir == 'U' && currentRow == 0) {
            return true;
        }
        if(dir == 'D' && currentRow == dim -1){
            return true;
        }
        if(dir == 'L' && currentCol == 0){
            return true;
        }
        if(dir == 'R' && currentCol == dim -1){
            return true;
        }
        return false;
    }

    public void go(int n){
        for(int step = 0; step<n; step++){
            Feld feld = brett.getBrett()[currentRow][currentCol];

            if(feld.isBoese()){
                continue;
            }

            char dir = feld.getDirection();
            int dim = brett.getDim();

            int newRow = currentRow;
            int newCol = currentCol;

            if(dir == 'U'){
                newRow = currentRow-1;
            }
            else if(dir == 'D'){
                newRow = currentRow+1;
            }
            else if(dir=='L'){
                newCol = currentCol-1;
            }
            else if(dir=='R'){
                newCol = currentCol+1;
            }

            if(newRow<0 || newRow>=dim || newCol < 0 || newCol >= dim){
                continue;
            }

            currentRow = newRow;
            currentCol = newCol;

        }

    }
}