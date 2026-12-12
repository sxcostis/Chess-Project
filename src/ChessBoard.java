import Pedine.Piece;
import Pedine.PiecePosition;
import Pedine.pedineDiverse.*;
import java.util.Arrays;

public class ChessBoard {
    private Piece[][] scachiera;

    public ChessBoard() {
        scachiera = new Piece[8][8];
        setUpChessBoard();
        printBoardByRow(scachiera);

        Pawn p = (Pawn) scachiera[3][0];
        System.out.println(p.canAttack(scachiera));


        printBoardByRow(scachiera);
    }

    private void printBoardByRow(Piece[][] board) {
        for (int row = 0; row < board.length; row++) {
            System.out.println("Riga " + row + ": " + Arrays.toString(board[row]));
        }
    }


    private void setUpChessBoard() {
        //Rooks
        scachiera[0][0] = new Rook( new PiecePosition(0, 0),1);
        scachiera[0][7] = new Rook( new PiecePosition(0, 7),1);
        scachiera[7][0] = new Rook( new PiecePosition(7, 0),0);
        scachiera[7][7] = new Rook( new PiecePosition(7, 7),0);
        //Knights
        scachiera[0][1] = new Knight( new PiecePosition(0, 1),1);
        scachiera[0][6] = new Knight( new PiecePosition(0, 6),1);
        scachiera[7][1] = new Knight( new PiecePosition(7, 1),0);
        scachiera[7][6] = new Knight( new PiecePosition(7, 6),0);
        //Bishops
        scachiera[0][2] = new Bishop( new PiecePosition(0, 2),1);
        scachiera[0][5] = new Bishop( new PiecePosition(0, 5),1);
        scachiera[7][2] = new Bishop( new PiecePosition(7, 2),0);
        scachiera[7][5] = new Bishop( new PiecePosition(7, 5),0);
        //Queens
        scachiera[0][3] = new Queen( new PiecePosition(0, 3),1);
        scachiera[7][3] = new Queen( new PiecePosition(7, 3),0);
        //Kings
        scachiera[0][4] = new King( new PiecePosition(0, 4),1);
        scachiera[7][4] = new King( new PiecePosition(7, 4),0);
        // Pawns
        for (int i = 0; i < 8; i++) {
            scachiera[1][i] = new Pawn( new PiecePosition(1, i),1);
            scachiera[6][i] = new Pawn( new PiecePosition(6, i),0);
        }
        scachiera[3][0] = new Pawn( new PiecePosition(3, 0),1);
        scachiera[4][1] = new King( new PiecePosition(4, 1),0);
    }
}
