import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class ClientListener implements Runnable
{
    private ObjectInputStream is = null;
    private ObjectOutputStream os = null;
    private ConnectFourFrame frame = null;

    //frame.repaint in here when text
    public ClientListener(ObjectInputStream is,
                           ObjectOutputStream os,
                           ConnectFourFrame frame) {
        this.is = is;
        this.os = os;
        this.frame = frame;

    }

    @Override
    public void run() {
        try
        {
            while(true)
            {
                CommandFromServer cfs = (CommandFromServer)is.readObject();

                // processes the received command
                if(cfs.getCommand() == CommandFromServer.RED_TURN) {
                    frame.setBlackConnected();
                    frame.setTurn(4);
                }
                else if(cfs.getCommand() == CommandFromServer.BLACK_TURN) {
                    frame.setTurn(5);
                }
                else if(cfs.getCommand() == CommandFromServer.MOVE)
                {
                    System.out.println("move command received");
                    String data = cfs.getData();
                    // pulls data for the move from the data field
                    int r = data.charAt(0) - '0';
                    int c = data.charAt(1) - '0';

                    // changes the board and redraw the screen

                    //idk abt this
                    frame.makeMoveMessage(r, c);
                }
                // handles the various end game states
                else if(cfs.getCommand() == CommandFromServer.TIE)
                {
                    frame.setText("Tie game.");

                }
                else if(cfs.getCommand() == CommandFromServer.RED_WINS)
                {
                    frame.setText("RED wins!");

                }
                else if(cfs.getCommand() == CommandFromServer.BLACK_WINS)
                {
                    frame.setText("BLACK wins!");

                }
                frame.repaint();
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }


}