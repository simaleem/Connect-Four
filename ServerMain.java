import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerMain
{
    public static void main(String[] args)
    {
        try
        {
            // creates a socket that allows connections on port 8001
            ServerSocket serverSocket = new ServerSocket(8001);

            // allow X to connect and build streams to / from X
            Socket redConnection = serverSocket.accept();
            ObjectOutputStream redOutputStream = new ObjectOutputStream(redConnection.getOutputStream());
            ObjectInputStream redInputStream = new ObjectInputStream(redConnection.getInputStream());

            // Lets the client know they are the X player
            redOutputStream.writeObject(new CommandFromServer(CommandFromServer.CONNECTED_AS_RED,null));
            System.out.println("RED has Connected.");

            // Creates a Thread to listen to the X client
            ServersListener sl = new ServersListener(redInputStream,redOutputStream,4);
            Thread t = new Thread(sl);
            t.start();

            // allow O to connect and build streams to / from O
            Socket blackConnection = serverSocket.accept();
            ObjectOutputStream blackOutputStream = new ObjectOutputStream(blackConnection.getOutputStream());
            ObjectInputStream blackInputStream = new ObjectInputStream(blackConnection.getInputStream());

            // Lets the client know they are the X player
            blackOutputStream.writeObject(new CommandFromServer(CommandFromServer.CONNECTED_AS_BLACK,null));
            System.out.println("BLACK has Connected.");

            // Creates a Thread to listen to the X client
            sl = new ServersListener(blackInputStream,blackOutputStream,5);
            t = new Thread(sl);
            t.start();

            redOutputStream.writeObject(new CommandFromServer(CommandFromServer.RED_TURN,null));
            blackOutputStream.writeObject(new CommandFromServer(CommandFromServer.RED_TURN,null));
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
