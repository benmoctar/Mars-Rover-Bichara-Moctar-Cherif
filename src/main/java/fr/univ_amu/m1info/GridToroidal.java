package fr.univ_amu.m1info;

public class GridToroidal implements Grid{
    private static int Width;
    private static int Height;
    private GridKind Kind;
    public GridToroidal(int Height, int Width){
        this.Height = Height;
        this.Width = Width;
        this.Kind = GridKind.TOROIDAL;
    }

    @Override
    public int getHeight() {
        return Height;
    }

    @Override
    public int getWidth() {
        return Width;
    }

    @Override
    public GridKind getKind() {
        return Kind;
    }
}
