package piece;

import main.Board;
import main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Piece {
    public BufferedImage image;
    public int x;
    public int y;
    public int col, row, preCol, preRow;
    public int color; // 0 for white, 1 for black
    public Piece hittingPiece;

    public Piece(int color, int col, int row){
        this.color = color;
        this.col = col;
        this.row = row;
        x = getX(col);
        y = getY(row);
        preCol = col;
        preRow = row;
    }

    public BufferedImage getImage(String imagePath){
        BufferedImage image = null;

        try{
            image = ImageIO.read(getClass().getResourceAsStream(imagePath + ".png"));
        }catch (IOException e){
            e.printStackTrace();
        }
        return image;
    }

    public int getX(int col){
        return col * Board.SQUARE_SIZE;
    }

    public int getY(int row){
        return row * Board.SQUARE_SIZE;
    }

    public int getCol(int x){
        return (x + Board.HALF_SQUARE_SIZE)/Board.SQUARE_SIZE;
    }
    public int getRow(int y){
        return (y + Board.HALF_SQUARE_SIZE)/Board.SQUARE_SIZE;
    }

    public int getIndex(){
        for (int index = 0; index < GamePanel.simPieces.size(); index++){
            if(GamePanel.simPieces.get(index) == this){
                return index;
            }
        }
        return 0;
    }

    public void updatePosition(){
        x = getX(col);
        y = getY(row);
        preCol = getCol(x);
        preRow = getRow(y);
    }

    public void resetPosition(){
        col = preCol;
        row = preRow;
        x = getX(col);
        y = getY(row);
    }

    public boolean canMove(int targetCol, int targetRow){
        return false;
    }

    public boolean isWithinBoard(int targetCol, int targetRow){
        if(targetCol >= 0 && targetCol <= 7 &&
        targetRow >= 0 && targetRow <= 7){
            return true;
        }
        return false;
    }

    public boolean isSameSquare(int targetCol, int targetRow){
        if(targetCol == preCol && targetRow == preRow){
            return true; // The target square is the same as the current square
        }
        return false; // The target square is different
    }

    public Piece getHittingPiece(int targetCol, int targetRow){
        for(Piece piece: GamePanel.simPieces){
            if(piece.col == targetCol && piece.row == targetRow && piece != this){
                return piece; // Return the piece that is being hit
            }
        }
        return null;
    }

    public boolean isValidSquare(int targetCol, int targetRow){
        hittingPiece = getHittingPiece(targetCol, targetRow);

        if(hittingPiece == null){ //This square is Vacant
            return true;
        } else { //This square is occupied
            if (hittingPiece.color != this.color){ //If the color is different, we can capture it
                return true;
            } else {
                hittingPiece = null; // Reset hittingPiece if it's the same color
            }
        }
        return false; // If the square is occupied by a piece of the same color, it's not valid
    }

    public boolean pieceIsOnStraightLine(int targetCol, int targetRow){
        //When Piece is moving to the left
        for(int c = preCol - 1; c > targetCol; c--){
            for (Piece piece: GamePanel.simPieces){
                if(piece.col == c && piece.row == targetRow) {
                    hittingPiece = piece;
                    return true;
                }
            }
        }
        //When Piece is moving to the right
        for(int c = preCol + 1; c < targetCol; c++){
            for (Piece piece: GamePanel.simPieces){
                if(piece.col == c && piece.row == targetRow) {
                    hittingPiece = piece;
                    return true;
                }
            }
        }
        //When Piece is moving to the up
        for(int r = preRow - 1; r > targetRow; r--){
            for (Piece piece: GamePanel.simPieces){
                if(piece.col == targetCol && piece.row == r) {
                    hittingPiece = piece;
                    return true;
                }
            }
        }
        //When Piece is moving to the down
        for(int r = preRow + 1; r < targetRow; r++){
            for (Piece piece: GamePanel.simPieces){
                if(piece.col == targetCol && piece.row == r) {
                    hittingPiece = piece;
                    return true;
                }
            }
        }
        return false;
    }

    public boolean pieceIsOnDiagonalLine(int targetCol, int targetRow){
        if(targetRow < preRow){
            //Up Left
            for(int c = preCol-1; c > targetCol; c--){
                int diff = Math.abs(c - preCol);
                for (Piece piece: GamePanel.simPieces){
                    if(piece.col == c && piece.row == preRow - diff) {
                        hittingPiece = piece;
                        return true;
                    }
                }
            }
            //Up Right
        }

        if (targetRow > preRow){
            //Down Left
            //Down Right
        }
        return false;
    }

    public void draw(Graphics2D g2D){
        g2D.drawImage(image, x, y, Board.SQUARE_SIZE, Board.SQUARE_SIZE, null);
    }
}
