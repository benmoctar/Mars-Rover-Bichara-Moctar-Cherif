package fr.univ_amu.m1info;

public class GridRectangular implements Grid{
    private static int Width;
    private static int Height;
    private GridKind Kind;
    public GridRectangular(int Height, int Width){
        this.Height = Height;
        this.Width = Width;
        this.Kind = GridKind.RECTANGULAR;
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
