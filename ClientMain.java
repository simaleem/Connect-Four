//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class ClientMain {
    public static void main(String[] args) {

        try{
            GameData gameData = new GameData();
            Socket socket = new Socket("127.0.0.1",8001);
            ObjectInputStream is = new ObjectInputStream(socket.getInputStream());
            ObjectOutputStream os = new ObjectOutputStream(socket.getOutputStream());

            // determine if playing as  red or black
            CommandFromServer cfs = (CommandFromServer) is.readObject();
            ConnectFourFrame frame;
            if(cfs.getCommand() == CommandFromServer.CONNECTED_AS_RED)
                frame = new ConnectFourFrame(gameData,os,4);
            else
                frame = new ConnectFourFrame(gameData,os, 5);
            ClientListener cl = new ClientListener(is,os,frame);
            Thread t = new Thread(cl);
            t.start();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}

