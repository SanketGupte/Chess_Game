package piece;

import static main.GamePanel.WHITE;

public class King extends Piece{
    public King(int color, int col, int row) {
        super(color, col, row);

        if(color==WHITE){
            image = getImage("/piece/w-King");
        } else {
            image = getImage("/piece/b-King");
        }
    }

    public boolean canMove(int targetCol, int targetRow){
        if(isWithinBoard(targetCol, targetRow)){
            if(Math.abs(targetCol - preCol) + Math.abs(targetRow - preRow) == 1 ||
             Math.abs(targetCol -preCol) * Math.abs(targetRow - preRow) == 1){
                return isValidSquare(targetCol, targetRow);
            }
        }
        return false;
    }
}
