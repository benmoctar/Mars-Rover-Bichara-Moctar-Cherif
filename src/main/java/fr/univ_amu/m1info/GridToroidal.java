package fr.univ_amu.m1info;

public class GridToroidal implements Grid {
    private final int width;
    private final int height;
    private final GridKind kind;

    public GridToroidal(int height, int width) {
        this.height = height;
        this.width  = width;
        this.kind   = GridKind.TOROIDAL;
    }

    @Override public int getHeight() { return height; }
    @Override public int getWidth() { return width; }
    @Override public GridKind getKind() { return kind; }

    @Override
    public Coordinates forward(Coordinates from, Direction dir) {
        int x = from.x(), y = from.y();
        int nx = switch (dir) {
            case EAST  -> x + 1;
            case WEST  -> x - 1;
            default    -> x;
        };
        int ny = switch (dir) {
            case NORTH -> y + 1;
            case SOUTH -> y - 1;
            default    -> y;
        };
        // wrap
        nx = (nx % width  + width)  % width;
        ny = (ny % height + height) % height;
        return new Coordinates(nx, ny);
    }

    @Override
    public boolean willExit(Coordinates from, Direction dir) {
        return false; // sur une grille toroidal, on ne “sort” jamais
    }
}
