package mg.ramat.kisary.manager;

import java.util.List;

import mg.ramat.kisary.model.Shape;
import mg.ramat.kisary.utils.GeomUtils;

public class SelectionManager {

    private Shape selectedShape;

    public Shape getSelectedShape() {
        return selectedShape;
    }

    // Identifie et sélectionne une forme contenant les coordonnées du toucher
    // en parcourant depuis la plus récente
    public Shape selectShapeAt(float x, float y, List<Shape> shapes) {
        for (int i = shapes.size() - 1; i >= 0; i--) {
            Shape shape = shapes.get(i);
            if (shape.contains(x, y)) {
                clearSelection();
                selectedShape = shape;
                selectedShape.setSelected(true);
                return selectedShape;
            }
        }
        clearSelection();
        return null;
    }

    public void clearSelection() {
        if (selectedShape != null) {
            selectedShape.setSelected(false);
            selectedShape = null;
        }
    }

    public boolean hasSelection() {
        return selectedShape != null;
    }

    // Déplace la forme sélectionnée selon les translations dx et dy
    public void moveSelected(float dx, float dy) {
        if (selectedShape != null) {
            selectedShape.moveBy(dx, dy);
        }
    }

    // Redimensionne la forme sélectionnée en ajustant les coordonnées de fin
    public void resizeSelected(float endX, float endY) {
        if (selectedShape != null) {
            selectedShape.resize(endX, endY);
        }
    }

    // Vérifie si le toucher est proche de la poignée de fin de la forme sélectionnée
    public boolean isNearResizeHandle(float x, float y) {
        if (selectedShape == null) {
            return false;
        }
        return GeomUtils.isNearPoint(x, y, selectedShape.getEndX(), selectedShape.getEndY(), 40.0f);
    }
}
