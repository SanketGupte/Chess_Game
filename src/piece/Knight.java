package piece;

import static main.GamePanel.WHITE;

public class Knight extends Piece{
    public Knight(int color, int col, int row) {
        super(color, col, row);

        if(color==WHITE){
            image = getImage("/piece/w-Horse");
        } else {
            image = getImage("/piece/b-Horse");
        }
    }

    public boolean canMove(int targetCol, int targetRow){
        if(isWithinBoard(targetCol, targetRow)){
            // A knight moves in an "L" shape: two squares in one direction and one square perpendicular
            // or one square in one direction and two squares perpendicular.
            // This means the absolute difference in one direction must be 2 and in the other direction
            // must be 1, or vice versa.
            if(Math.abs(targetCol -preCol) * Math.abs(targetRow - preRow) == 2){
                return isValidSquare(targetCol, targetRow);
            }
        }
        return false;
    }
}
