package mg.ramat.kisary.export;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;

import java.util.List;

import mg.ramat.kisary.model.Shape;

public class BitmapExporter {

    // Dessine toutes les formes dans un bitmap hors écran sur fond blanc
    public static Bitmap exportToBitmap(int width, int height, List<Shape> shapes) {
        int w = width > 0 ? width : 1080;
        int h = height > 0 ? height : 1920;

        Bitmap bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(Color.WHITE);

        for (Shape shape : shapes) {
            boolean wasSelected = shape.isSelected();
            shape.setSelected(false); // Masque la poignée de sélection pendant l'export

            shape.draw(canvas);

            shape.setSelected(wasSelected); // Restaure l'état initial
        }

        return bitmap;
    }
}
