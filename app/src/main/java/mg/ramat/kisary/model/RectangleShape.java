package mg.ramat.kisary.model;

import android.graphics.Canvas;
import android.graphics.RectF;

public class RectangleShape extends Shape {

    public RectangleShape(float startX, float startY) {
        super(startX, startY);
    }

    @Override
    public void draw(Canvas canvas) {
        RectF rect = new RectF(
                Math.min(startX, endX),
                Math.min(startY, endY),
                Math.max(startX, endX),
                Math.max(startY, endY)
        );

        if (fillEnabled && fillPaint != null) {
            canvas.drawRect(rect, fillPaint);
        }
        if (borderPaint != null) {
            canvas.drawRect(rect, borderPaint);
        }
    }

    @Override
    public boolean contains(float x, float y) {
        float minX = Math.min(startX, endX);
        float maxX = Math.max(startX, endX);
        float minY = Math.min(startY, endY);
        float maxY = Math.max(startY, endY);

        // Vérifie si le point est dans la boîte englobante avec une marge tactile de 15 px
        return x >= minX - 15 && x <= maxX + 15 && y >= minY - 15 && y <= maxY + 15;
    }

    @Override
    public Shape clone() {
        RectangleShape copy = new RectangleShape(startX, startY);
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
