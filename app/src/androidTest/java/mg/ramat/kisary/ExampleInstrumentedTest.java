package mg.ramat.kisary;

import android.content.Context;

import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

/**
 * Exemple de test instrumenté, exécuté sur un appareil Android.
 *
 * @see <a href="http://d.android.com/tools/testing">Documentation des tests</a>
 */
@RunWith(AndroidJUnit4.class)
public class ExampleInstrumentedTest {
    @Test
    public void useAppContext() {
        // Contexte de l'application testée.
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        assertEquals("mg.ramat.kisary", appContext.getPackageName());
    }
}
