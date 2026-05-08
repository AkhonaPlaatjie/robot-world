public class Obstacle {
    public int topLeftX;
    public int topLeftY;
    public int bottomRightX;
    public int bottomRightY;

    public Obstacle(int topLeftX, int topLeftY, int bottomRightX, int bottomRightY){
        this.topLeftX = topLeftX;
        this.topLeftY = topLeftY;
        this.bottomRightX = bottomRightX;
        this.bottomRightY = bottomRightY;
    }
    boolean blockPosition(int x, int y){
        //is x between topLeftX and bottomRightX
        //AND is y between topLeftY and bottomRightY
        if (x >= topLeftX && x <= bottomRightX && y >= topLeftY && y <= bottomRightY){
            return true;
        }
        return false;
    }

}
