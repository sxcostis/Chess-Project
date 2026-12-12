package Pedine;

public class Piece
{
    private PiecePosition position;
    private int color; // 0 o 1, 0 per Bianchi e 1 per Neri

    public Piece(PiecePosition position, int color)
    {
        this.position = position;
        this.color = color;
    }

    public PiecePosition getPosition()
    {
        return position;
    }

    public int getColor()
    {
        return color;
    }

    public void setPosition(PiecePosition position) { this.position = position; }
}
