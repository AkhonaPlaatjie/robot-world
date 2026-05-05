import java.util.*;
public class Main {
    public static void main(String[] args) {
        //create the world
        World world = new World(10, 10, 5);
        //create a robot called "Hal" starting at position 0,0
        Robot myRobot = new Robot("Hal", 0, 0);

        //checking if the position is available before adding
        if (world.isPositionAvailable(0,0)){
            world.addRobot(myRobot);
            System.out.println("Hal joined the world");
        }else {
            System.out.println("Position taken");
        }
        //moving the robot
        myRobot.moveForward();
        myRobot.turnLeft();
        //print its status
        System.out.println(myRobot.reportstatus());

        //adding robot to the world
        world.addRobot(myRobot);
        System.out.println(myRobot.reportstatus());


    }
}
