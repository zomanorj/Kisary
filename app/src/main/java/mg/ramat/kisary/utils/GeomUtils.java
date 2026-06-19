package mg.ramat.kisary.utils;

public class GeomUtils {

    // Calcule la distance entre un point et un segment de droite
    public static double distanceToSegment(float px, float py, float x1, float y1, float x2, float y2) {
        float dx = x2 - x1;
        float dy = y2 - y1;
        if (dx == 0 && dy == 0) {
            return Math.hypot(px - x1, py - y1);
        }
        float t = ((px - x1) * dx + (py - y1) * dy) / (dx * dx + dy * dy);
        t = Math.max(0, Math.min(1, t));
        float nearestX = x1 + t * dx;
        float nearestY = y1 + t * dy;
        return Math.hypot(px - nearestX, py - nearestY);
    }

    // Vérifie si un point est proche d'un autre selon un seuil donné
    public static boolean isNearPoint(float x1, float y1, float x2, float y2, float threshold) {
        return Math.hypot(x1 - x2, y1 - y2) <= threshold;
    }
}
