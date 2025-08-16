package main;

import java.awt.*;

public class Board {
    final int MAX_COL = 8; // Maximum number of columns
    final int MAX_ROW = 8; // Maximum number of rows
    public static final int SQUARE_SIZE = 100; // Size of each square in pixels
    public static final int HALF_SQUARE_SIZE = SQUARE_SIZE/2;

    public void draw(Graphics2D g2D) {
        int c=0;
        for(int row = 0; row < MAX_ROW; row++) {
            for(int col = 0; col < MAX_COL; col++) {
                if(c==0){
                    g2D.setColor(new Color(210, 165, 125));
                    c=1;
                } else {
                    g2D.setColor(new Color(175, 115, 70));
                    c=0;
                }
                g2D.fillRect(col*SQUARE_SIZE, row*SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
            }
            if(c == 0){
                c = 1; // Reset color for the next row
            } else {
                c = 0; // Reset color for the next row
            }
        }
    }
}
