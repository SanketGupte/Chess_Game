package piece;

import static main.GamePanel.WHITE;

public class Queen extends Piece{
    public Queen(int color, int col, int row) {
        super(color, col, row);

        if(color==WHITE){
            image = getImage("/piece/w-Queen");
        } else {
            image = getImage("/piece/b-Queen");
        }
    }
}
