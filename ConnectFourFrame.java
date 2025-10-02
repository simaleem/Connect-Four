
//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Arrays;

//do timer when one person closes with thread
// when tie or someone wins, allow right click, if right click, send message to other person to restart and then clear board

public class ConnectFourFrame extends JFrame implements MouseListener, KeyListener {

    ObjectOutputStream os;
    private String text = "";
    private int turn;
    private int player;
    private boolean blackConnected;
    private GameData gameData = null;
    private boolean gameOver;

    public ConnectFourFrame(GameData gameData, ObjectOutputStream os, int player) {
        super("Connect Four");
        this.gameData = gameData;
        this.os = os;
        this.turn = 4;
        this.player = player;
        this.blackConnected = false;
        this.gameOver = false;
        addMouseListener(this);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        if (player == 4) {
            text = "Waiting for B to Connect";
        } else {
            text = "Waiting for R to Connect";
        }

        setSize(600, 600);
        setResizable(false);
        setAlwaysOnTop(true);
        setVisible(true);
    }

    public void setBlackConnected() {
        blackConnected = true;
    }

    public void paint(Graphics g) {
        // draws the background
        g.setColor(Color.YELLOW);
        g.fillRect(0, 0, 600, 600);

        // draws the display text to the screen
        g.setColor(Color.BLACK);
        g.setFont(new Font("Times New Roman", Font.BOLD, 30));
        g.drawString(text, 20, 55);

        // draws the connect four circles to the screen
        g.setColor(Color.WHITE);

        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 6; c++) {
                g.fillOval((r + 1) * 65, (c + 2) * 71, 60, 60);
            }
        }

        // draws the player moves to the screen
        g.setFont(new Font("Times New Roman", Font.BOLD, 70));
        for (int r = 0; r < gameData.getBoard().length; r++) {
            for (int c = 0; c < gameData.getBoard()[0].length; c++)
                if (gameData.getBoard()[r][c] == 4) {
                    g.setColor(Color.RED);
                    g.fillOval((c + 1) * 65, (r + 2) * 71, 60, 60);
                } else if (gameData.getBoard()[r][c] == 5) {
                    g.setColor(Color.BLACK);
                    g.fillOval((c + 1) * 65, (r + 2) * 71, 60, 60);
                }
        }

    }

    public void setText(String text) {
        this.text = text;
        repaint();
    }

    public void setTurn(int turn) {
        this.turn = turn;
        String color = "red";
        if(player == 4)
        {
            color = "B";
        }
        else
            color = "R";
        if (player == turn) {
            text = "Your turn";
        } else {
            text = color + "'s turn.";
        }
        repaint();
    }

    public void makeMove(int r, int c) throws IOException {
        // check if it's taken;

        if (this.turn != player || !blackConnected || gameOver) {
            return;
        }

        if (gameData.getBoard()[r][c] == GameData.EMPTY &&
                (r == gameData.getBoard().length - 1 ||
                        gameData.getBoard()[r + 1][c] != GameData.EMPTY)) {
            os.writeObject(new CommandFromClient(CommandFromClient.MOVE, "" + r + c));
        }

        repaint();
    }

    public void makeMoveMessage(int r, int c) throws IOException {
        // check if it's taken;

        String color = "";
        gameData.getBoard()[r][c] = turn;
        if (turn == 4) {
            setTurn(5);
        } else if (turn == 5) {
            setTurn(4);
        }

        System.out.println("status: " + status());

        if(status() == 4)
        {
            color = "R";
        }
        else if (status() == 5)
        {
            color = "B";
        }
        if(status() == 0)
        {
            text = "It's a tie! (r to restart)";
            gameOver = true;
        }

        else if(status() != -1) {
            text = color + " wins! (r to restart)";
            gameOver = true;
        }
        repaint();
    }

    @Override
    public void mousePressed(MouseEvent e) {
        //if someone wins do rught click stuff
        //if someone wins do rught click stuff
        int x = e.getX();
        int y = e.getY();

        if (x < 600 && y < 600) {
            //check if in empty circle, or very bottom in that col, make a reastart command when right click after someone wins/tie
            int column = getColumn(x);
            int row = getRow(y);
            int maxRows = gameData.getBoard().length;
            int maxColumns = gameData.getBoard()[0].length;

            if (row < maxRows && column < maxColumns) {
                try {
                    // os.writeObject(new CommandFromClient(CommandFromClient.MOVE, "" + y + x + turn));
                    makeMove(row, column);
                } catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
    }


    public int status() {
        int count;
        int r;
        for(count = 0; count <= 3; ++count) {
            for(r = 0; r <= 3; ++r) {
                if (gameData.getBoard()[count][r] == 4 && gameData.getBoard()[count][r + 1] == 4 && gameData.getBoard()[count][r + 2] == 4 && gameData.getBoard()[count][r + 3] == 4) {
                    return 4;
                }

                if (gameData.getBoard()[count][r] == 5 && gameData.getBoard()[count][r + 1] == 5 && gameData.getBoard()[count][r + 2] == 5 && gameData.getBoard()[count][r + 3] == 5) {
                    return 5;
                }
            }
        }

        for(count = 0; count < 3; ++count) {
            for(r = 0; r < 3; ++r) {
                if (gameData.getBoard()[count][r] == 4 && gameData.getBoard()[count + 1][r + 1] == 4 && gameData.getBoard()[count + 2][r + 2] == 4 && gameData.getBoard()[count + 3][r + 3] == 4) {
                    return 4;
                }

                if (gameData.getBoard()[count][r] == 5 && gameData.getBoard()[count + 1][r + 1] == 5 && gameData.getBoard()[count + 2][r + 2] == 5 && gameData.getBoard()[count + 3][r + 3] == 5) {
                    return 5;
                }
            }
        }

        for(count = 3; count >= 0; --count) {
            for(r = 0; r < 3; ++r) {
                if (gameData.getBoard()[count][r] == 4 && gameData.getBoard()[count - 1][r + 1] == 4 && gameData.getBoard()[count - 2][r + 2] == 4 && gameData.getBoard()[count - 3][r + 3] == 4) {
                    return 4;
                }

                if (gameData.getBoard()[count][r] == 5 && gameData.getBoard()[count - 1][r + 1] == 5 && gameData.getBoard()[count - 2][r + 2] == 5 && gameData.getBoard()[count - 3][r + 3] == 5) {
                    return 5;
                }
            }
        }

        for(count = 0; count < 3; count++) {
            for(r = 0; r <= 2; r++) {
                if (gameData.getBoard()[r][count] == 4 && gameData.getBoard()[r + 1][count] == 4 && gameData.getBoard()[r + 2][count] == 4 && gameData.getBoard()[r + 3][count] == 4) {
                    return 4;
                }

                if (gameData.getBoard()[r][count] == 5 && gameData.getBoard()[r + 1][count] == 5 && gameData.getBoard()[r + 2][count] == 5 && gameData.getBoard()[r + 3][count] == 5) {
                    return 5;
                }
            }
        }

        count = 0;

        for(r = 0; r < gameData.getBoard().length; ++r) {
            for(int c = 0; c < gameData.getBoard()[0].length; ++c) {
                if (gameData.getBoard()[r][c] != 6) {
                    ++count;
                }
            }
        }
        if (count == 42) {
            return 0;
        }
        return -1;
    }


    public int getRow(int x) {
        return x / 71 - 2;
    }

    public int getColumn(int x) {
        return x / 65 - 1;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        char key = e.getKeyChar();
        if(key == 'r' && (status() == 4 || status() == 5  || status() == 0 ))
        {
            try
            {

                os.writeObject(new CommandFromClient(CommandFromClient.RESTART, ""));


            }catch(Exception ex)
            {
                ex.printStackTrace();
            }

        }
        else
        {
            int r;
            int c;
            switch (key) {
                case '1':

                    c = 0;
                    break;
                case '2':

                    c = 1;
                    break;
                case '3':

                    c = 2;
                    break;
                case '4':

                    c = 3;
                    break;
                case '5':

                    c = 4;
                    break;
                case '6':

                    c = 5;
                    break;
                case '7':

                    c = 6;
                    break;
                default:
                    c = r = -1;
            }

            r = row(c);
            if(c!= -1 && r != -1)
            {
                try
                {
                    System.out.println("writing to server " + c + r+  player);
                    os.writeObject(new CommandFromClient(CommandFromClient.MOVE,"" + c + r+ player));
                    repaint();
                }catch (Exception ex)
                {
                    ex.printStackTrace();
                }

            }
        }






//    @Override
//    public void keyTyped(KeyEvent e) {
//       // if(gameOver) {
//        if(status() == 4 || status() == 5  || status() == 0 ){
//                char key1 = e.getKeyChar();
//                System.out.println(turn);
//                System.out.println(key1);
//                if (key1 == '1'){
//                    System.out.println("right clicked");
//                    //  os.writeObject(new CommandFromClient(CommandFromClient.RESTART, "" + player));
//                    if(this.turn != player) {
//                        text = "Waiting for other player to agree to a new game.";
//                    }
//                    else {
//                        text = player + " wants to restart. Right click to restart";
//                        char key2 = e.getKeyChar();
//                        if(key2 == '1')
//                        {
//                            gameData.reset();
//                        }
//                    }
//                }
//
    }

    public int row (int column)
    {
        for(int i = gameData.getBoard().length - 1; i >= 0; i--)
        {
            if(gameData.getBoard()[i][column] == ' ')
            {
                return  i;
            }
        }
        return -1;
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}


