package Pedine.pedineDiverse;

import Pedine.Piece;
import Pedine.PiecePosition;

// movimento fatto ma in gui deve essere richiamato
// canAttack deve essere richiamato ogni voltta che fa il movimento
//  promuovere c'é ma devo richiamarlo e virificare dopo ogni movimento di pawn ma senza ui non so se posso implementarlo


public class Pawn extends Piece
{

    public Pawn(PiecePosition position, int color)
    {
        super(position, color);
    }

    public boolean movePiece(int x, int y, Piece[][] scacchiera)
    {

        int x_piece = getPosition().getPositionX();
        int y_piece = getPosition().getPositionY();

        int direzione = (getColor() == 0) ? -1 : 1;

        int dx = (x - x_piece) * direzione;
        int dy = y - y_piece;

        if (dx == 1 && dy == 0)
        {

            if (scacchiera[x][y] == null)
            {

                scacchiera[x][y] = this;
                scacchiera[x_piece][y_piece] = null;

                setPosition(new PiecePosition(x, y));

                return true;
            }
        }

        if((direzione == -1 && x_piece == 6 || direzione == 1 && x_piece == 1) && (dx == 2 && dy == 0))
        {
            if(scacchiera[x][y] == null && scacchiera[x-direzione][y] == null)
            {
                scacchiera[x][y] = this;
                scacchiera[x_piece][y_piece] = null;
                setPosition(new PiecePosition(x,y));

                return true;
            }
        }

        if(dx==1 && (dy==-1 || dy==1))
        {
            if(scacchiera[x][y] != null && scacchiera[x][y].getColor() != getColor() )
            {
                scacchiera[x][y] = this;
                scacchiera[x_piece][y_piece] = null;
                setPosition(new PiecePosition(x,y));

                return true;
            }
        }


        return false;
    }

    public boolean canAttack(Piece[][] scachiera)
    {
        int direzione = (getColor() == 0) ? -1 : 1;
        int x_piece = getPosition().getPositionX();
        int y_piece = getPosition().getPositionY();

        switch (direzione)
        {
            case -1:
            {
                if (y_piece == 0 && scachiera[x_piece - 1][y_piece + 1] instanceof King && scachiera[x_piece - 1][y_piece + 1].getColor() != getColor())
                    return true;

                if (y_piece == 7 && scachiera[x_piece - 1][y_piece - 1] instanceof King && scachiera[x_piece - 1][y_piece - 1].getColor() != getColor())
                    return true;

                if(y_piece!= 0 && y_piece!=7 && (scachiera[x_piece-1][y_piece-1] instanceof King && getColor() != scachiera[x_piece-1][y_piece-1].getColor() || scachiera[x_piece-1][y_piece+1] instanceof King && getColor() != scachiera[x_piece-1][y_piece+1].getColor()))
                    return true;

                break;
            }

            case 1:
            {
                if (y_piece == 0 && scachiera[x_piece + 1][y_piece + 1] instanceof King && scachiera[x_piece + 1][y_piece + 1].getColor() != getColor())
                    return true;

                if (y_piece == 7 && scachiera[x_piece + 1][y_piece - 1] instanceof King && scachiera[x_piece + 1][y_piece - 1].getColor() != getColor())
                    return true;

                if(y_piece != 0 && y_piece != 7 && (scachiera[x_piece+1][y_piece+1] instanceof King && getColor() != scachiera[x_piece+1][y_piece+1].getColor() || scachiera[x_piece+1][y_piece-1] instanceof King && getColor() != scachiera[x_piece+1][y_piece-1].getColor()))
                    return true;

                break;
            }
        }

        return false;
    }

    public void promotePawn(Piece[][] scachiera, int tipo_promozione)
    {
        int x = getPosition().getPositionX();
        int y = getPosition().getPositionY();

            //tipo_promozione: 0 x Queen, 1 x Rook, 2 x Bishop, 3 x Knight


        if((getColor() == 0 && x==7) || (getColor()==1 && x==0))
        {
            Piece scelta_nuova;

            switch (tipo_promozione)
            {
                case 0:
                {
                    scelta_nuova = new Queen(new PiecePosition(x,y), getColor());
                    break;
                }
                case 1:
                {
                    scelta_nuova = new Rook(new PiecePosition(x,y), getColor());
                    break;
                }
                case 2:
                {
                    scelta_nuova = new Bishop(new PiecePosition(x,y), getColor());
                    break;
                }
                case 3:
                {
                    scelta_nuova = new Knight(new PiecePosition(x,y), getColor());
                    break;
                }
                default:
                    return;
            }

            scachiera[x][y] = scelta_nuova;
        }


    }
}