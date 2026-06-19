package mg.ramat.kisary.model;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.DashPathEffect;

public abstract class Shape implements Cloneable {

    protected float startX;
    protected float startY;
    protected float endX;
    protected float endY;

    protected int strokeColor;
    protected int fillColor;
    protected float strokeWidth;
    protected boolean fillEnabled;
    protected boolean isDashed;
    protected boolean isSelected;

    protected transient Paint borderPaint;
    protected transient Paint fillPaint;

    public Shape(float startX, float startY) {
        this.startX = startX;
        this.startY = startY;
        this.endX = startX;
        this.endY = startY;
        initPaints();
    }

    protected void initPaints() {
        borderPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        borderPaint.setStyle(Paint.Style.STROKE);

        fillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        fillPaint.setStyle(Paint.Style.FILL);
    }

    public void setEndPoint(float endX, float endY) {
        this.endX = endX;
        this.endY = endY;
    }

    public void setStrokeColor(int color) {
        this.strokeColor = color;
        if (borderPaint != null) {
            borderPaint.setColor(color);
        }
    }

    public void setFillColor(int color) {
        this.fillColor = color;
        if (fillPaint != null) {
            fillPaint.setColor(color);
        }
    }

    public void setStrokeWidth(float width) {
        this.strokeWidth = width;
        if (borderPaint != null) {
            borderPaint.setStrokeWidth(width);
        }
    }

    public void setFillEnabled(boolean enabled) {
        this.fillEnabled = enabled;
    }

    public void setDashed(boolean dashed) {
        this.isDashed = dashed;
        if (borderPaint != null) {
            if (dashed) {
                borderPaint.setPathEffect(new DashPathEffect(new float[]{10f, 10f}, 0));
            } else {
                borderPaint.setPathEffect(null);
            }
        }
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public float getStartX() {
        return startX;
    }

    public float getStartY() {
        return startY;
    }

    public float getEndX() {
        return endX;
    }

    public float getEndY() {
        return endY;
    }

    public int getStrokeColor() {
        return strokeColor;
    }

    public int getFillColor() {
        return fillColor;
    }

    public float getStrokeWidth() {
        return strokeWidth;
    }

    public boolean isFillEnabled() {
        return fillEnabled;
    }

    public boolean isDashed() {
        return isDashed;
    }

    public abstract void draw(Canvas canvas);

    public abstract boolean contains(float x, float y);

    public void moveBy(float dx, float dy) {
        startX += dx;
        startY += dy;
        endX += dx;
        endY += dy;
    }

    public void resize(float newEndX, float newEndY) {
        this.endX = newEndX;
        this.endY = newEndY;
    }

    @Override
    public abstract Shape clone();
}