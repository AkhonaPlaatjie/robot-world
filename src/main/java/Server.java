import java.net.ServerSocket;

public class Server {
    public static final int PORT = 5000;
    private World world;
    private ServerSocket serverSocket;

    public Server(){
        world = new World(10, 10, 5);
    }

    public void start(){

    }
}
