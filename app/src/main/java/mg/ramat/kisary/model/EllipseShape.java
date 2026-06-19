package mg.ramat.kisary.model;

import android.graphics.Canvas;
import android.graphics.RectF;

public class EllipseShape extends Shape {

    public EllipseShape(float startX, float startY) {
        super(startX, startY);
    }

    @Override
    public void draw(Canvas canvas) {
        RectF bounds = new RectF(
                Math.min(startX, endX),
                Math.min(startY, endY),
                Math.max(startX, endX),
                Math.max(startY, endY)
        );

        if (fillEnabled && fillPaint != null) {
            canvas.drawOval(bounds, fillPaint);
        }
        if (borderPaint != null) {
            canvas.drawOval(bounds, borderPaint);
        }
    }

    @Override
    public boolean contains(float x, float y) {
        float cx = (startX + endX) / 2.0f;
        float cy = (startY + endY) / 2.0f;
        float rx = Math.abs(endX - startX) / 2.0f;
        float ry = Math.abs(endY - startY) / 2.0f;

        if (rx == 0 || ry == 0) {
            return false;
        }

        // Applique la formule de l'ellipse avec une marge tactile de 15 px
        float termX = (x - cx) / (rx + 15.0f);
        float termY = (y - cy) / (ry + 15.0f);
        return (termX * termX) + (termY * termY) <= 1.0;
    }

    @Override
    public Shape clone() {
        EllipseShape copy = new EllipseShape(startX, startY);
        copy.setEndPoint(endX, endY);
        copy.setStrokeColor(strokeColor);
        copy.setFillColor(fillColor);
        copy.setStrokeWidth(strokeWidth);
        copy.setFillEnabled(fillEnabled);
        copy.setDashed(isDashed);
        copy.setSelected(isSelected);
        return copy;
    }
}
