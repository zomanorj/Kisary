package mg.ramat.kisary.manager;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import mg.ramat.kisary.model.EllipseShape;
import mg.ramat.kisary.model.LineShape;
import mg.ramat.kisary.model.RectangleShape;
import mg.ramat.kisary.model.Shape;
import mg.ramat.kisary.utils.FileUtils;

public class SaveLoadManager {

    private static final String SAVE_FILE = "kisary_board.json";

    // Sauvegarde l'état courant de la liste des formes en tableau JSON dans les fichiers locaux
    public static void saveDrawing(Context context, List<Shape> shapes) {
        try {
            JSONArray array = new JSONArray();
            for (Shape shape : shapes) {
                JSONObject obj = new JSONObject();
                String typeStr = "LINE";
                if (shape instanceof RectangleShape) {
                    typeStr = "RECTANGLE";
                } else if (shape instanceof EllipseShape) {
                    typeStr = "ELLIPSE";
                }

                obj.put("type", typeStr);
                obj.put("startX", (double) shape.getStartX());
                obj.put("startY", (double) shape.getStartY());
                obj.put("endX", (double) shape.getEndX());
                obj.put("endY", (double) shape.getEndY());
                obj.put("strokeColor", shape.getStrokeColor());
                obj.put("fillColor", shape.getFillColor());
                obj.put("strokeWidth", (double) shape.getStrokeWidth());
                obj.put("fillEnabled", shape.isFillEnabled());
                obj.put("isDashed", shape.isDashed());

                array.put(obj);
            }
            FileUtils.writeTextFile(context, SAVE_FILE, array.toString());
        } catch (JSONException | IOException e) {
            // À ignorer ici ou à journaliser en production
        }
    }

    // Charge le tableau JSON local des formes et recrée les modèles correspondants
    public static List<Shape> loadDrawing(Context context) {
        List<Shape> shapes = new ArrayList<>();
        try {
            String content = FileUtils.readTextFile(context, SAVE_FILE);
            if (content == null || content.trim().isEmpty()) {
                return shapes;
            }

            JSONArray array = new JSONArray(content);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                String type = obj.getString("type");
                float startX = (float) obj.getDouble("startX");
                float startY = (float) obj.getDouble("startY");
                float endX = (float) obj.getDouble("endX");
                float endY = (float) obj.getDouble("endY");

                Shape shape;
                if ("RECTANGLE".equals(type)) {
                    shape = new RectangleShape(startX, startY);
                } else if ("ELLIPSE".equals(type)) {
                    shape = new EllipseShape(startX, startY);
                } else {
                    shape = new LineShape(startX, startY);
                }

                shape.setEndPoint(endX, endY);
                shape.setStrokeColor(obj.getInt("strokeColor"));
                shape.setFillColor(obj.getInt("fillColor"));
                shape.setStrokeWidth((float) obj.getDouble("strokeWidth"));
                shape.setFillEnabled(obj.getBoolean("fillEnabled"));
                shape.setDashed(obj.getBoolean("isDashed"));

                shapes.add(shape);
            }
        } catch (JSONException | IOException e) {
            // À ignorer ici ou à journaliser en production
        }
        return shapes;
    }
}
