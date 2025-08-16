package main;

import piece.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GamePanel extends JPanel implements Runnable {

    public static final int WIDTH = 1100;
    public static final int HEIGHT = 800;
    final int FPS = 60; // Frames per second
    private Thread gameThread; // Thread for the game loop
    Board board = new Board(); // Instance of the Board class
    Mouse mouse = new Mouse(); // Instance of the Mouse class

    public static ArrayList<Piece> pieces= new ArrayList<>(); // List to hold pieces
    public static ArrayList<Piece> simPieces= new ArrayList<>(); // List to hold pieces
    Piece activePiece;

    // Constants for piece colors
    // 0 for white, 1 for black
    public static final int WHITE = 0;
    public static final int BLACK = 1;
    int currentColor = WHITE;

    //Booleans
    boolean canMove;
    boolean validSquare;

    public GamePanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        addMouseMotionListener(mouse);
        addMouseListener(mouse);

        setPieces();
        copyPieces(pieces, simPieces);
    }

    public void launchGame() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void setPieces(){
        //White pieces
        pieces.add(new Pawn(WHITE, 0, 6));
        pieces.add(new Pawn(WHITE, 1, 6));
        pieces.add(new Pawn(WHITE, 2, 6));
        pieces.add(new Pawn(WHITE, 3, 6));
        pieces.add(new Pawn(WHITE, 4, 6));
        pieces.add(new Pawn(WHITE, 5, 6));
        pieces.add(new Pawn(WHITE, 6, 6));
        pieces.add(new Pawn(WHITE, 7, 6));
        pieces.add(new Rook(WHITE, 0, 7));
        pieces.add(new Rook(WHITE, 7, 7));
        pieces.add(new Knight(WHITE, 1, 4));
        pieces.add(new Knight(WHITE, 6, 7));
        pieces.add(new Bishop(WHITE, 2, 7));
        pieces.add(new Bishop(WHITE, 5, 7));
        pieces.add(new Queen(WHITE, 3, 7));
        pieces.add(new King(WHITE, 4, 7));

        //Black pieces
        pieces.add(new Pawn(BLACK, 0, 1));
        pieces.add(new Pawn(BLACK, 1, 1));
        pieces.add(new Pawn(BLACK, 2, 1));
        pieces.add(new Pawn(BLACK, 3, 1));
        pieces.add(new Pawn(BLACK, 4, 1));
        pieces.add(new Pawn(BLACK, 5, 1));
        pieces.add(new Pawn(BLACK, 6, 1));
        pieces.add(new Pawn(BLACK, 7, 1));
        pieces.add(new Rook(BLACK, 0, 0));
        pieces.add(new Rook(BLACK, 7, 0));
        pieces.add(new Knight(BLACK, 1, 0));
        pieces.add(new Knight(BLACK, 6, 0));
        pieces.add(new Bishop(BLACK, 2, 0));
        pieces.add(new Bishop(BLACK, 5, 0));
        pieces.add(new Queen(BLACK, 3, 0));
        pieces.add(new King(BLACK, 4, 0));
    }

    private void copyPieces(ArrayList<Piece> source, ArrayList<Piece> target) {
        target.clear();
        target.addAll(source);
    }

    @Override
    public void run(){

        double drawInterval = (double) 1000000000 / FPS; // Convert FPS to nanoseconds
        double delta = 0; // Time difference accumulator
        long lastTime = System.nanoTime(); // Get the current time in nanoseconds
        long currentTime;

        while(gameThread != null){

            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;

            if(delta >= 1){
                update();
                repaint(); // Call paintComponent to redraw the panel
                delta--; // Reset delta
            }
        }

    }

    private void update(){
        //Mouse Button Pressed Logic
        if(mouse.pressed){
            // If the active piece is null, check if we can pick a piece
            if(activePiece == null){
                for(Piece p: simPieces){
                    // Check if the piece is clicked and matches the current color
                    if(p.color == currentColor &&
                    p.col == mouse.x/Board.SQUARE_SIZE &&
                    p.row == mouse.y/Board.SQUARE_SIZE){
                        activePiece = p; // Set the active piece
                    }
                }
            } else  {
                // If the player is holding a piece, we simulate the move
                simulate();
            }
        }

        //Mouse Button Released Logic
        if(!mouse.pressed && activePiece != null){
            // If the player releases the mouse button, we check if the move is valid
            if(validSquare) {
                //Move Confirmed
                //Update the pieces list in case the piece is captured and removed during the simulation
                copyPieces(simPieces, pieces);
                activePiece.updatePosition(); // Update the piece's position
            } else {
                //the move is not valid so reset the move
                copyPieces(pieces, simPieces); // Reset the simulation pieces to the original state
                activePiece.resetPosition(); // Reset the piece's position if the move is invalid
                activePiece = null; // Release the piece
            }
        }
    }

    private void simulate(){

        canMove = false;
        validSquare = false;

        //Reset the piece list in every loop
        //This is basically for restoring  the removed piece during the simulation
        copyPieces(pieces, simPieces);

        //If piece is being held, update its position
        activePiece.x = mouse.x - Board.HALF_SQUARE_SIZE; // Center the piece on the mouse
        activePiece.y = mouse.y - Board.HALF_SQUARE_SIZE; // Center the piece on the mouse

        activePiece.col = activePiece.getCol(activePiece.x);
        activePiece.row = activePiece.getRow(activePiece.y);

        //Check if the piece can move to the target square
        if(activePiece.canMove(activePiece.col, activePiece.row)){
            canMove = true;

            //If hitting a piece, we need to remove it from the simulation
            if(activePiece.hittingPiece != null){
                simPieces.remove(activePiece.hittingPiece.getIndex());
            }
            validSquare = true;
        }
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D g2D = (Graphics2D) g; // Cast to Graphics2D for better rendering
        //Board drawing
        board.draw(g2D);

        //Draw pieces
        for(Piece piece : simPieces){
            piece.draw(g2D);
        }

        if(activePiece != null){
            if (canMove){
                g2D.setColor(Color.WHITE);
                g2D.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.7f)); // Set transparency
                g2D.fillRect(activePiece.col*Board.SQUARE_SIZE,
                        activePiece.row*Board.SQUARE_SIZE,
                        Board.SQUARE_SIZE,
                        Board.SQUARE_SIZE); // Highlight the square
                g2D.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f)); // Reset transparency
            }
            activePiece.draw(g2D); // Draw the active piece
        }

    }

}
