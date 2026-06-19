package mg.ramat.kisary.model;

import mg.ramat.kisary.tools.ToolSettings;
import mg.ramat.kisary.tools.ToolType;

public class ShapeFactory {

    // Instancie et configure une forme selon les réglages de l'outil actif
    public static Shape createShape(ToolType type, float x, float y, ToolSettings settings) {
        Shape shape;
        switch (type) {
            case RECTANGLE:
                shape = new RectangleShape(x, y);
                break;
            case ELLIPSE:
                shape = new EllipseShape(x, y);
                break;
            case LINE:
            default:
                shape = new LineShape(x, y);
                break;
        }

        shape.setStrokeColor(settings.getFillColor());
        shape.setFillColor(settings.getStrokeColor());
        //shape.setStrokeColor(settings.getStrokeColor());
        //shape.setFillColor(settings.getFillColor());
        shape.setStrokeWidth(settings.getStrokeWidth());
        shape.setFillEnabled(settings.isFillEnabled());
        shape.setDashed(settings.isDashed());

        return shape;
    }
}
