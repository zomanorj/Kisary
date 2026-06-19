package mg.ramat.kisary.manager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import mg.ramat.kisary.model.Shape;

public class ShapeManager {

    private final List<Shape> shapes;

    public ShapeManager() {
        shapes = new ArrayList<>();
    }

    public void addShape(Shape shape) {
        shapes.add(shape);
    }

    public void removeShape(Shape shape) {
        shapes.remove(shape);
    }

    public void removeLastShape() {
        if (!shapes.isEmpty()) {
            shapes.remove(shapes.size() - 1);
        }
    }

    public void clear() {
        shapes.clear();
    }

    public List<Shape> getShapes() {
        return Collections.unmodifiableList(shapes);
    }

    public void setShapes(List<Shape> newShapes) {
        shapes.clear();
        shapes.addAll(newShapes);
    }

    public boolean isEmpty() {
        return shapes.isEmpty();
    }
}