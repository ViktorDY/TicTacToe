package no.uib.inf101.sem2.view;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import java.awt.Container;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class TicTacToeGUI extends JFrame{
    private Container pane;
    private String currentPlayer;
    private JButton [][] board;
    private JButton no_button = new JButton("No");
    private JButton yes_button = new JButton("Yes");
    private boolean hasWinner;
    private JMenuBar menuBar;
    private JMenu menu;
    private JMenuItem quit;
    private JMenuItem newGame;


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
        board = new JButton [3][3];
        
        hasWinner = false;
        initializeBoard();
        initializedMenuBar();
        resetBoard();
        togglePlayer();

    }

    private void initializedMenuBar(){
        menuBar = new JMenuBar();
        menu = new JMenu("Options");
        newGame = new JMenuItem("New Game");
        newGame.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                resetBoard();
            }
        });

        quit = new JMenuItem("Quit");
        quit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                System.exit(0);
            }
        });

        menu.add(newGame);
        menu.add(quit);
        menuBar.add(menu);
        setJMenuBar(menuBar);
    }

    private void resetBoard(){
        currentPlayer = "x";
        hasWinner = false;
        for(int i = 0; i<3; i++){
            for(int j = 0; j<3; j++){
                board[i][j].setText("");
            }
        }
    }

    private void initializeBoard(){
        for(int i = 0; i<3; i++){
            for(int j = 0; j<3; j++){
                JButton btn = new JButton();
                btn.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 100));
                btn.setFocusable(false);
                board[i][j] = btn;
                btn.addActionListener(new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e){
                        if(((JButton)e.getSource()).getText().equals("")){
                            btn.setText(currentPlayer);
                            hasWinner();
                            togglePlayer();
                        }
                    }  
                });
                pane.add(btn);
            }
        }
    }

    private void togglePlayer(){
        if(currentPlayer.equals("x")){
            currentPlayer = "o";
        } else {
            currentPlayer = "x";
        }
    }

    
    
    
    private void hasWinner(){
        
        Object[] options = {yes_button, no_button};
    
        yes_button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                JOptionPane.getRootFrame().dispose();
                resetBoard();
            }
        });
    
        no_button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                System.exit(0);
            }
        });
        //horizontal check
        for(int i =0; i<3; i++){
            int j = 0;
            if(board[i][j].getText().equals(currentPlayer) && board[i][j+1].getText().equals(currentPlayer) && board[i][j+2].getText().equals(currentPlayer)){
                // JOptionPane.showMessageDialog(null, "Player " + currentPlayer + " has won.");
                JOptionPane.showOptionDialog(null, "Player " + currentPlayer + " has won. Play again?", "Congratulations!",
                0, 3,null, options, options[0]);
                hasWinner = true;
            }
        }
        
        //vertical check
        for(int i =0; i<3; i++){
            int j = 0;

            if(board[j][i].getText().equals(currentPlayer) && board[j+1][i].getText().equals(currentPlayer) && board[j+2][i].getText().equals(currentPlayer)){
                JOptionPane.showOptionDialog(null, "Player " + currentPlayer + " has won. Play again?", "Congratulations!",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,null, options, options[0]);
                hasWinner = true;
            }
        }

        //diagonal check
        if(board[0][0].getText().equals(currentPlayer) && board[1][1].getText().equals(currentPlayer) && board[2][2].getText().equals(currentPlayer)){
            JOptionPane.showOptionDialog(null, "Player " + currentPlayer + " has won. Play again?", "Congratulations!",
            JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,null, options, options[0]);
            hasWinner = true;
        } else if (board[2][0].getText().equals(currentPlayer) && board[1][1].getText().equals(currentPlayer) && board[0][2].getText().equals(currentPlayer)){
            JOptionPane.showOptionDialog(null, "Player " + currentPlayer + " has won. Play again?", "Congratulations!",
            JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,null, options, options[0]);
            hasWinner = true;
        }

        
    }
}



