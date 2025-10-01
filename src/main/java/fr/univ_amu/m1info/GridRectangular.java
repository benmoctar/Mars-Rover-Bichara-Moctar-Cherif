package fr.univ_amu.m1info;

public class GridRectangular implements Grid {
    private final int width;
    private final int height;
    private final GridKind kind;

    public GridRectangular(int height, int width) {
        this.height = height;
        this.width = width;
        this.kind = GridKind.RECTANGULAR;
    }

    @Override public int getHeight() { return height; }
    @Override public int getWidth() { return width; }
    @Override public GridKind getKind() { return kind; }

    @Override
    public Coordinates forward(Coordinates from, Direction dir) {
        // pas de wrap ici : on renvoie la coordonnée "cible brute"
        int x = from.x(), y = from.y();
        return switch (dir) {
            case NORTH -> new Coordinates(x, y + 1);
            case SOUTH -> new Coordinates(x, y - 1);
            case EAST  -> new Coordinates(x + 1, y);
            case WEST  -> new Coordinates(x - 1, y);
        };
    }

    @Override
    public boolean willExit(Coordinates from, Direction dir) {
        Coordinates target = forward(from, dir);
        return target.x() < 0 || target.x() >= width || target.y() < 0 || target.y() >= height;
    }
}
