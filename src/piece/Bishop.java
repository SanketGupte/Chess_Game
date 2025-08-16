package piece;

import static main.GamePanel.WHITE;

public class Bishop extends Piece{
    public Bishop(int color, int col, int row) {
        super(color, col, row);

        if(color==WHITE){
            image = getImage("/piece/w-Bishop");
        } else {
            image = getImage("/piece/b-Bishop");
        }
    }

    public boolean canMove(int targetCol, int targetRow){
        if(isWithinBoard(targetCol, targetRow) && !isSameSquare(targetCol, targetRow)){
            // A rook moves in straight lines, either horizontally or vertically.
            // This means either the column or the row must be the same.
            if(Math.abs(targetCol - preCol) == Math.abs(targetRow - preRow) && !pieceIsOnDiagonalLine(targetCol, targetRow)){
                return isValidSquare(targetCol, targetRow);
            }
        }
        return false;
    }
}
