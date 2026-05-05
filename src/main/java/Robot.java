public class Robot {
    //attributes here
    public String name;
    public int x;
    public int y;
    public String direction;

    //Methods
    void moveForward(){
        y += 1;

    }
    void turnLeft(){
        if (direction.equals("North")){
            direction = "West";
        } else if (direction.equals("West")) {
            direction = "South";
        } else if (direction.equals("South")) {
            direction = "East";
        } else if (direction.equals("East")) {
            direction = "North";
        }
    }

    void turnRight(){
        if (direction.equals("North")){
            direction = "East";
        } else if (direction.equals("East")) {
            direction = "South";
        } else if (direction.equals("South")) {
            direction = "West";
        } else if (direction.equals("West")) {
            direction = "North";
        }
    }
    public String reportstatus(){
        return " i am " + name + " at positon " + x + "," + y + " facing " + direction;
    }

    //constructors
    Robot(String name, int x, int y){
        this.name = name;
        this.x = x;
        this.y = y;
        this.direction = "North";
    }

}
