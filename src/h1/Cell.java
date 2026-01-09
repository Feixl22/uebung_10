package h1;

public class Cell {
    private int indexRow;
    private int indexCol;
    private boolean alive;
    private int numLivingNeighbors;
    private boolean isAliveNextGen;

    public Cell(int indexrow, int indexCol, boolean alive){
        this.indexRow = indexrow;
        this.indexCol = indexCol;
        this.alive = alive;
        this.numLivingNeighbors = 0;
        this.isAliveNextGen = false;
    }

    public Cell(int indexRow, int indexCol){
        this.indexRow = indexRow;
        this.indexCol = indexCol;
        this.alive = false;
        this.numLivingNeighbors = 0;
        this.isAliveNextGen = false;
    }

    public int getIndexRow(){
        return indexRow;
    }

    public void setIndexRow(int indexRow){
        this.indexRow = indexRow;
    }

    public int getIndexCol(){
        return indexCol;
    }

    public void setIndexCol(int indexCol){
        this.indexCol = indexCol;
    }

    public boolean isAlive() {
        return alive;
    }

    public void setAlive(boolean alive){
        this.alive = alive;
    }

    public int getNumLivingNeighbors(){
        return numLivingNeighbors;
    }

    public void setNumLivingNeighbors(int numLivingNeighbors){
        this.numLivingNeighbors = numLivingNeighbors;
    }

    public boolean isAliveNextGen(){
        return isAliveNextGen;
    }

    public void setAliveNextGen(boolean aliveNextGen){
        this.isAliveNextGen = aliveNextGen;
    }

    public void countLivingNeighbors(Cell[][] gridArray){
        int count = 0;

        for(int i=indexRow-1;i<=indexRow+1;i++){
            for(int j=indexCol-1;j<=indexCol+1;j++){

                if(i==indexRow && j==indexCol){
                    continue;
                }
                if(i<0 || i>=gridArray.length){
                    continue;
                }
                if(j<0 || j>=gridArray[i].length){
                    continue;
                }

                if(gridArray[i][j].isAlive()){
                    count++;
                }

            }
        }

        this.numLivingNeighbors = count;
        decideNextStatus();
    }

    private void decideNextStatus(){
        if(alive) {
            this.isAliveNextGen = (numLivingNeighbors == 2 || numLivingNeighbors == 3);
        } else {
            this.isAliveNextGen = (numLivingNeighbors == 3);
        }
    }
}
