package piece;

import static main.GamePanel.WHITE;

public class Pawn extends Piece{
    public Pawn(int color, int col, int row) {
        super(color, col, row);

        if(color==WHITE){
            image = getImage("/piece/w-pawn");
        } else {
            image = getImage("/piece/b-pawn");
        }
    }
}
