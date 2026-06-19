package mg.ramat.kisary.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.DashPathEffect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import mg.ramat.kisary.manager.HistoryManager;
import mg.ramat.kisary.manager.SelectionManager;
import mg.ramat.kisary.manager.ShapeManager;
import mg.ramat.kisary.model.Shape;
import mg.ramat.kisary.model.ShapeFactory;
import mg.ramat.kisary.tools.ToolSettings;
import mg.ramat.kisary.tools.ToolType;

public class DrawingView extends View {

    private final ShapeManager shapeManager;
    private final HistoryManager historyManager;
    private final SelectionManager selectionManager;
    private final ToolSettings toolSettings;

    private Shape currentShape;
    private float lastTouchX;
    private float lastTouchY;
    private boolean isResizing = false;
    private boolean isDragging = false;

    //context: environnement androit actuel (ressource, theme, fichier, ...)
    //attrs: les attributs definis dans le XML
    public DrawingView(Context context, AttributeSet attrs) {
        super(context, attrs);

        shapeManager = new ShapeManager();
        historyManager = new HistoryManager(shapeManager);
        selectionManager = new SelectionManager();
        toolSettings = new ToolSettings();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        for (Shape shape : shapeManager.getShapes()) {
            shape.draw(canvas);
        }

        if (currentShape != null) {
            currentShape.draw(canvas);
        }

        drawSelectionOutline(canvas);
    }

    private void drawSelectionOutline(Canvas canvas) {
        if (!selectionManager.hasSelection()) {
            return;
        }

        Shape selected = selectionManager.getSelectedShape();

        // Met en évidence le contour de la forme
        Paint outlinePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        outlinePaint.setStyle(Paint.Style.STROKE);
        outlinePaint.setStrokeWidth(3.0f);
        outlinePaint.setColor(0xFF5C33A8); // Violet principal de l'application
        outlinePaint.setPathEffect(new DashPathEffect(new float[]{12f, 12f}, 0));

        float minX = Math.min(selected.getStartX(), selected.getEndX());
        float maxX = Math.max(selected.getStartX(), selected.getEndX());
        float minY = Math.min(selected.getStartY(), selected.getEndY());
        float maxY = Math.max(selected.getStartY(), selected.getEndY());

        canvas.drawRect(minX, minY, maxX, maxY, outlinePaint);

        // Dessine la poignée circulaire de redimensionnement aux coordonnées de fin
        Paint handlePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        handlePaint.setStyle(Paint.Style.FILL);
        handlePaint.setColor(0xFF5C33A8);

        canvas.drawCircle(selected.getEndX(), selected.getEndY(), 18.0f, handlePaint);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        float x = event.getX();
        float y = event.getY();

        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                handleActionDown(x, y);
                break;
            case MotionEvent.ACTION_MOVE:
                handleActionMove(x, y);
                break;
            case MotionEvent.ACTION_UP:
                handleActionUp();
                break;
        }

        invalidate();
        return true;
    }

    private void handleActionDown(float x, float y) {
        if (toolSettings.getCurrentTool() == ToolType.SELECT) {
            if (selectionManager.isNearResizeHandle(x, y)) {
                historyManager.saveState();
                isResizing = true;
            } else {
                Shape shape = selectionManager.selectShapeAt(x, y, shapeManager.getShapes());
                if (shape != null) {
                    historyManager.saveState();
                    isDragging = true;
                    lastTouchX = x;
                    lastTouchY = y;
                }
            }
        } else {
            historyManager.saveState();
            currentShape = ShapeFactory.createShape(toolSettings.getCurrentTool(), x, y, toolSettings);
        }
    }

    private void handleActionMove(float x, float y) {
        if (toolSettings.getCurrentTool() == ToolType.SELECT) {
            if (isResizing) {
                selectionManager.resizeSelected(x, y);
            } else if (isDragging) {
                float dx = x - lastTouchX;
                float dy = y - lastTouchY;
                selectionManager.moveSelected(dx, dy);
                lastTouchX = x;
                lastTouchY = y;
            }
        } else if (currentShape != null) {
            currentShape.setEndPoint(x, y);
        }
    }

    private void handleActionUp() {
        if (toolSettings.getCurrentTool() != ToolType.SELECT && currentShape != null) {
            shapeManager.addShape(currentShape);
            currentShape = null;
        }
        isDragging = false;
        isResizing = false;
    }

    public ShapeManager getShapeManager() {
        return shapeManager;
    }

    public ToolSettings getToolSettings() {
        return toolSettings;
    }

    public SelectionManager getSelectionManager() {
        return selectionManager;
    }

    public void undo() {
        historyManager.undo();
        selectionManager.clearSelection();
        invalidate();
    }

    public void redo() {
        historyManager.redo();
        selectionManager.clearSelection();
        invalidate();
    }

    public void deleteSelected() {
        if (selectionManager.hasSelection()) {
            historyManager.saveState();
            shapeManager.removeShape(selectionManager.getSelectedShape());
            selectionManager.clearSelection();
            invalidate();
        }
    }

    public void clearCanvas() {
        historyManager.saveState();
        shapeManager.clear();
        selectionManager.clearSelection();
        invalidate();
    }
}
