package mg.ramat.kisary.manager;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import mg.ramat.kisary.model.Shape;

public class HistoryManager {

    private final ShapeManager shapeManager;
    private final Stack<List<Shape>> undoStack;
    private final Stack<List<Shape>> redoStack;

    public HistoryManager(ShapeManager shapeManager) {
        this.shapeManager = shapeManager;
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
    }

    // Sauvegarde une copie des formes actuelles avant modification
    public void saveState() {
        undoStack.push(cloneList(shapeManager.getShapes()));
        redoStack.clear();
    }

    public void undo() {
        if (!canUndo()) {
            return;
        }

        redoStack.push(cloneList(shapeManager.getShapes()));
        List<Shape> previousState = undoStack.pop();
        shapeManager.setShapes(previousState);
    }

    public void redo() {
        if (!canRedo()) {
            return;
        }

        undoStack.push(cloneList(shapeManager.getShapes()));
        List<Shape> nextState = redoStack.pop();
        shapeManager.setShapes(nextState);
    }

    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    public boolean canRedo() {
        return !redoStack.isEmpty();
    }

    public void clear() {
        undoStack.clear();
        redoStack.clear();
    }

    private List<Shape> cloneList(List<Shape> original) {
        List<Shape> clone = new ArrayList<>();
        for (Shape shape : original) {
            clone.add(shape.clone());
        }
        return clone;
    }
}
