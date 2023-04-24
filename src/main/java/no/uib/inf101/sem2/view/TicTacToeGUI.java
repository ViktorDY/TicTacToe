package no.uib.inf101.sem2.view;

import no.uib.inf101.sem2.grid.GameBoard;

import java.awt.Container;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;


public class TicTacToeGUI extends JFrame{
    public Container pane;
    public static String currentPlayer;
    public boolean hasWinner;
    public ArrayList<String> counter = new ArrayList<String>(8);
    public JButton no_button = new JButton("No");
    public JButton yes_button = new JButton("Yes");
    public Object[] options = {yes_button, no_button};

    private GameBoard gameBoard;
     
    /** Constructor method for creating an instance of TicTacToeGUI class. 
     *  It initializes the instance variables, creates a game board using 
     *  GameBoard class, sets the layout of the pane to a 3x3 grid and shows 
     *  the window with specified dimensions and title. */
    public TicTacToeGUI(){
        super();
        pane = getContentPane();
        pane.setLayout(new GridLayout(3,3));
        setTitle("TicTacToe");
        setSize(500,500);
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);

        currentPlayer = "x";
        hasWinner = false;
        gameBoard = new GameBoard(this);
        togglePlayer();
    }

    /**This method clears the counter ArrayList, sets the current player to "x",
     * sets hasWinner to false, resets the GameBoard instance and sets the 
     * current player to "x". */
    public void resetBoard(){
        counter.clear();
        currentPlayer = "x";
        hasWinner = false;
        gameBoard.resetBoard();
        currentPlayer = "x";
    }

    /**This method switches the current player from "x" to "o" or vice versa,
     * depending on which player's turn it currently is. */
    public void togglePlayer(){
        if(currentPlayer.equals("x")){
            currentPlayer = "o";
        } else {
            currentPlayer = "x";
        }
    }

    /**This method calls the hasWinner() method of the GameBoard instance. */
    public void hasWinner(){
        gameBoard.hasWinner();
    }
    
    /**This method shows a pop-up message with the name of the player who won 
     * and asks if the players want to play again. */
    public void showWinner(){
        JOptionPane.showOptionDialog(null, "Player " + currentPlayer + " has won. Play again?", "Congratulations!",
            JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,null, options, options[0]);
    }
    
    /**This method terminates the game and closes the window. */
    public void exitGame(){
        System.exit(0);
    }
}