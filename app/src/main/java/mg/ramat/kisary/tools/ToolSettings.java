package mg.ramat.kisary.tools;

public class ToolSettings {

    private int strokeColor = 0xFF000000;
    private int fillColor = 0xFFFFFFFF;
    private float strokeWidth = 8.0f;
    private boolean fillEnabled = false;
    private boolean isDashed = false;
    private ToolType currentTool = ToolType.LINE;

    public int getStrokeColor() {
        return strokeColor;
    }

    public void setStrokeColor(int strokeColor) {
        this.strokeColor = strokeColor;
    }

    public int getFillColor() {
        return fillColor;
    }

    public void setFillColor(int fillColor) {
        this.fillColor = fillColor;
    }

    public float getStrokeWidth() {
        return strokeWidth;
    }

    public void setStrokeWidth(float strokeWidth) {
        this.strokeWidth = strokeWidth;
    }

    public boolean isFillEnabled() {
        return fillEnabled;
    }

    public void setFillEnabled(boolean fillEnabled) {
        this.fillEnabled = fillEnabled;
    }

    public boolean isDashed() {
        return isDashed;
    }

    public void setDashed(boolean dashed) {
        this.isDashed = dashed;
    }

    public ToolType getCurrentTool() {
        return currentTool;
    }

    public void setCurrentTool(ToolType currentTool) {
        this.currentTool = currentTool;
    }
}
