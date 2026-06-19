package mg.ramat.kisary.model;

import android.graphics.Canvas;
import mg.ramat.kisary.utils.GeomUtils;

public class LineShape extends Shape {

    public LineShape(float startX, float startY) {
        super(startX, startY);
        fillPaint = null;
    }

    @Override
    public void draw(Canvas canvas) {
        if (borderPaint != null) {
            canvas.drawLine(startX, startY, endX, endY, borderPaint);
        }
    }

    @Override
    public boolean contains(float x, float y) {
        // Seuil de proximité de 30 pixels pour la sélection tactile
        return GeomUtils.distanceToSegment(x, y, startX, startY, endX, endY) <= 30.0;
    }

    @Override
    public Shape clone() {
        LineShape copy = new LineShape(startX, startY);
        copy.setEndPoint(endX, endY);
        copy.setStrokeColor(strokeColor);
        copy.setStrokeWidth(strokeWidth);
        copy.setDashed(isDashed);
        copy.setSelected(isSelected);
        return copy;
    }
}
