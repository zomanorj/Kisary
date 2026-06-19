package mg.ramat.kisary.utils;

import android.content.Context;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.IOException;

public class FileUtils {

    // Écrit une chaîne de texte dans un fichier local propre à l'application
    public static void writeTextFile(Context context, String filename, String content) throws IOException {
        File file = new File(context.getFilesDir(), filename);
        try (FileOutputStream stream = new FileOutputStream(file)) {
            stream.write(content.getBytes());
        }
    }

    // Lit un fichier local propre à l'application sous forme de texte
    public static String readTextFile(Context context, String filename) throws IOException {
        File file = new File(context.getFilesDir(), filename);
        if (!file.exists()) {
            return null;
        }

        StringBuilder builder = new StringBuilder();
        try (FileInputStream stream = new FileInputStream(file);
             BufferedReader reader = new BufferedReader(new InputStreamReader(stream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                builder.append(line).append("\n");
            }
        }
        return builder.toString();
    }
}
