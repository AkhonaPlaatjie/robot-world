import java.util.ArrayList;
import java.util.List;

public class World {
    //attributes
    public int width;
    public int height;
    public List<Robot> robots;
    public int visability; // numbers of steps
    public List<Obstacle> obstacles;

    //costructors

    World(int width, int height, int visability){
        this.width = width;
        this.height = height;
        this.robots = new ArrayList<>();
        this.visability = visability;
        this.obstacles = new ArrayList<>();

    }

    //methods
    void addRobot(Robot robot){
        robots.add(robot);

    }
    void isPosition(){

    }
    boolean isOutBound(int x, int y){
        //must check if x or y is outside the world edges
        if (x > width/2 || x < -width/2 || y > height/2 || y < -height/2){
            //return true if outside of bounds
            return true;
        }
        //return false if inside
        return false;
    }
    void dump(){

    }
    boolean isPositionAvailable(int x, int y){
        for (Robot robot : robots){
            //we are checking if robot.x == x AND robot.y == y
            if (robot.x == x && robot.y == y){
                return false; //this show there's a robot at the spot
            }
        }
        return true; // here there is a no robot found
    }
    void addObstacle(Obstacle obstacle){
        obstacles.add(obstacle);

    }

}
