package fr.univ_amu.m1info;

public interface Grid {
    int getHeight();
    int getWidth();
    GridKind getKind();

    /** Coordonnée atteinte si on avance d’une case dans la direction dir (applique le wrap si nécessaire). */
    Coordinates forward(Coordinates from, Direction dir);

    /** true si avancer depuis 'from' en 'dir' ferait sortir de la grille (donc destruction en RECTANGULAR). */
    boolean willExit(Coordinates from, Direction dir);
}
