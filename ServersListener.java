import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class ServersListener implements Runnable
{
    private ObjectInputStream is;
    private ObjectOutputStream os;

    // Stores the which player this listener is for
    private int player;

    // static data that is shared between both listeners
    private static int turn = 4;
    private static GameData gameData = new GameData();
    private static ArrayList<ObjectOutputStream> outs = new ArrayList<>();


    public ServersListener(ObjectInputStream is, ObjectOutputStream os, int player) {
        this.is = is;
        this.os = os;
        this.player = player;
        outs.add(os);
    }

    @Override
    public void run() {
        try
        {
            while(true)
            {
                System.out.println("received");
                CommandFromClient cfc = (CommandFromClient) is.readObject();

                // handle the received command
                if(cfc.getCommand()==CommandFromClient.MOVE)
                {
                    // pulls data for the move from the data field
                    String data=cfc.getData();
                    int r = data.charAt(0) - '0';
                    int c = data.charAt(1) - '0';

                    // changes the server side game board
                    gameData.getBoard()[r][c] = player;

                    // sends the move out to both players
                    sendCommand(new CommandFromServer(CommandFromServer.MOVE,data));

                    // changes the turn and checks to see if the game is over
                    // changeTurn();
                    // checkGameOver();
                }
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public void changeTurn()
    {
        // changes the turn
        if(turn==4)
            turn = 5;
        else
            turn =4;

        // informs both client of the new player turn
        if (turn == 4)
            sendCommand(new CommandFromServer(CommandFromServer.RED_TURN, null));
        else
            sendCommand(new CommandFromServer(CommandFromServer.BLACK_TURN, null));
    }

    public void checkGameOver()
    {
        int command = -1;
        if(gameData.status() == GameData.DRAW)
            command = CommandFromServer.TIE;
        else if(gameData.status() == GameData.RED_WINS)
            command = CommandFromServer.RED_WINS;
        else if(gameData.status() == GameData.BLACK_WINS)
            command = CommandFromServer.BLACK_WINS;

        // if the game ended, informs both clients of the game's end state
        if(command!=-1)
            sendCommand(new CommandFromServer(command, null));
    }
    public void sendCommand(CommandFromServer cfs)
    {
        // Sends command to both players
        for (ObjectOutputStream o : outs) {
            try {
                o.writeObject(cfs);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
