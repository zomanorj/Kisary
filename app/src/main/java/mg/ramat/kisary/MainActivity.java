package mg.ramat.kisary;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import mg.ramat.kisary.export.BitmapExporter;
import mg.ramat.kisary.export.ShareManager;
import mg.ramat.kisary.tools.ToolSettings;
import mg.ramat.kisary.tools.ToolType;
import mg.ramat.kisary.view.DrawingView;

//creation de l'ecran android
public class MainActivity extends AppCompatActivity {

    private DrawingView drawingView;
    private ToolSettings settings;

    // Vues des outils du haut
    private LinearLayout btnLine;
    private ImageView imgLine;
    private TextView txtLine;

    private LinearLayout btnRectangle;
    private ImageView imgRectangle;
    private TextView txtRectangle;

    private LinearLayout btnEllipse;
    private ImageView imgEllipse;
    private TextView txtEllipse;

    private LinearLayout btnSelect;
    private ImageView imgSelect;
    private TextView txtSelect;

    // Vues des couleurs du contour
    private View btnColorBlack;
    private View btnColorRed;
    private View btnColorBlue;
    private View btnColorGreen;
    private View btnColorYellow;
    private View btnColorPurple;
    private View btnColorWhite;
    private View btnColorCustom;

    // Vues des couleurs de remplissage
    private View btnFillNone;
    private View btnFillLightRed;
    private View btnFillLightBlue;
    private View btnFillLightGreen;
    private View btnFillLightYellow;
    private View btnFillLightPurple;
    private View btnFillTransparent;
    private View btnFillCustom;

    // Vues de la navigation du bas
    private ImageView imgNavDraw;
    private TextView txtNavDraw;
    private ImageView imgNavClear;
    private TextView txtNavClear;
    private ImageView imgNavDelete;
    private TextView txtNavDelete;
    private ImageView imgNavSelect;
    private TextView txtNavSelect;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        drawingView = findViewById(R.id.drawingView);
        settings = drawingView.getToolSettings();

        //preparation
        initUpperToolbar();
        initContourColors();
        initFillColors();
        initThicknessSeekBar();  //epaisseur
        initBottomNavigation();
        initToolbarActions();

        selectTool(ToolType.LINE); //par defaut
        selectColor(0xFF212121); //noir
        selectFill(false, 0xFFFFFFFF);
        selectWidth(8.0f);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(android.R.id.content),
                (view, insets) -> {

                    Insets statusBarInsets =
                            insets.getInsets(WindowInsetsCompat.Type.statusBars());

                    findViewById(R.id.topToolbar)
                            .setPadding(
                                    dpToPx(16),
                                    statusBarInsets.top,
                                    dpToPx(16),
                                    0
                            );

                    return insets;
                }
        );
    }

    //convertir le dp en px
    private int dpToPx(int dp) {
        return Math.round(
                dp * getResources().getDisplayMetrics().density
        );
    }

    //prepare les outils du haut
    private void initUpperToolbar() {
        btnLine = findViewById(R.id.btnLine);
        imgLine = findViewById(R.id.imgLine);
        txtLine = findViewById(R.id.txtLine);

        btnRectangle = findViewById(R.id.btnRectangle);
        imgRectangle = findViewById(R.id.imgRectangle);
        txtRectangle = findViewById(R.id.txtRectangle);

        btnEllipse = findViewById(R.id.btnEllipse);
        imgEllipse = findViewById(R.id.imgEllipse);
        txtEllipse = findViewById(R.id.txtEllipse);

        btnSelect = findViewById(R.id.btnSelect);
        imgSelect = findViewById(R.id.imgSelect);
        txtSelect = findViewById(R.id.txtSelect);

        btnLine.setOnClickListener(v -> selectTool(ToolType.LINE));
        btnRectangle.setOnClickListener(v -> selectTool(ToolType.RECTANGLE));
        btnEllipse.setOnClickListener(v -> selectTool(ToolType.ELLIPSE));
        btnSelect.setOnClickListener(v -> selectTool(ToolType.SELECT));
    }

    //changer l'outil acctif
    private void selectTool(ToolType tool) {
        settings.setCurrentTool(tool);
        drawingView.getSelectionManager().clearSelection();
        drawingView.invalidate();
        updateToolSelection(tool);
        updateBottomNavSelection(tool);
    }

    private void initContourColors() {
        btnColorBlack = findViewById(R.id.btnColorBlack);
        btnColorRed = findViewById(R.id.btnColorRed);
        btnColorBlue = findViewById(R.id.btnColorBlue);
        btnColorGreen = findViewById(R.id.btnColorGreen);
        btnColorYellow = findViewById(R.id.btnColorYellow);
        btnColorPurple = findViewById(R.id.btnColorPurple);
        btnColorWhite = findViewById(R.id.btnColorWhite);
        btnColorCustom = findViewById(R.id.btnColorCustom);

        btnColorBlack.setOnClickListener(v -> selectColor(0xFF212121));
        btnColorRed.setOnClickListener(v -> selectColor(0xFFE53935));
        btnColorBlue.setOnClickListener(v -> selectColor(0xFF1E88E5));
        btnColorGreen.setOnClickListener(v -> selectColor(0xFF43A047));
        btnColorYellow.setOnClickListener(v -> selectColor(0xFFC107));
        btnColorPurple.setOnClickListener(v -> selectColor(0xFF9C27B0));
        btnColorWhite.setOnClickListener(v -> selectColor(0xFFFFFFFF));
        btnColorCustom.setOnClickListener(v -> showCustomColorDialog(true));
    }

    private void selectColor(int color) {
        settings.setStrokeColor(color);
        updateColorSelection(color);
    }

    private void initFillColors() {
        btnFillNone = findViewById(R.id.btnFillNone);
        btnFillLightRed = findViewById(R.id.btnFillLightRed);
        btnFillLightBlue = findViewById(R.id.btnFillLightBlue);
        btnFillLightGreen = findViewById(R.id.btnFillLightGreen);
        btnFillLightYellow = findViewById(R.id.btnFillLightYellow);
        btnFillLightPurple = findViewById(R.id.btnFillLightPurple);
        btnFillTransparent = findViewById(R.id.btnFillTransparent);
        btnFillCustom = findViewById(R.id.btnFillCustom);

        btnFillNone.setOnClickListener(v -> selectFill(false, 0xFFFFFFFF));
        btnFillLightRed.setOnClickListener(v -> selectFill(true, 0xFFFFCDD2));
        btnFillLightBlue.setOnClickListener(v -> selectFill(true, 0xFFBBDEFB));
        btnFillLightGreen.setOnClickListener(v -> selectFill(true, 0xFFC8E6C9));
        btnFillLightYellow.setOnClickListener(v -> selectFill(true, 0xFFFFF9C4));
        btnFillLightPurple.setOnClickListener(v -> selectFill(true, 0xFFE1BEE7));
        btnFillTransparent.setOnClickListener(v -> selectFill(true, 0x80E0E0E0));
        btnFillCustom.setOnClickListener(v -> showCustomColorDialog(false));
    }

    //activer ou desactiver le rempissage
    private void selectFill(boolean enabled, int color) {
        settings.setFillEnabled(enabled);
        settings.setFillColor(color);
        updateFillSelection(enabled, color);
    }

    private void initThicknessSeekBar() {
        SeekBar sbThickness = findViewById(R.id.sbThickness);
        TextView txtThicknessValue = findViewById(R.id.txtThicknessValue);

        sbThickness.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                float width = progress + 1.0f; // De 1 a 20 px
                settings.setStrokeWidth(width);
                txtThicknessValue.setText((int) width + " px");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void selectWidth(float width) {
        settings.setStrokeWidth(width);
        SeekBar sbThickness = findViewById(R.id.sbThickness);
        sbThickness.setProgress((int) width - 1);
        TextView txtThicknessValue = findViewById(R.id.txtThicknessValue);
        txtThicknessValue.setText((int) width + " px");
    }

    private void initBottomNavigation() {
        imgNavDraw = findViewById(R.id.imgNavDraw);
        txtNavDraw = findViewById(R.id.txtNavDraw);
        imgNavClear = findViewById(R.id.imgNavClear);
        txtNavClear = findViewById(R.id.txtNavClear);
        imgNavDelete = findViewById(R.id.imgNavDelete);
        txtNavDelete = findViewById(R.id.txtNavDelete);
        imgNavSelect = findViewById(R.id.imgNavSelect);
        txtNavSelect = findViewById(R.id.txtNavSelect);

        findViewById(R.id.navDraw).setOnClickListener(v -> selectTool(ToolType.LINE));
        findViewById(R.id.navClear).setOnClickListener(v -> drawingView.clearCanvas());
        findViewById(R.id.navDelete).setOnClickListener(v -> drawingView.deleteSelected());
        findViewById(R.id.navSelect).setOnClickListener(v -> selectTool(ToolType.SELECT));
    }

    private void initToolbarActions() {
        findViewById(R.id.btnUndo).setOnClickListener(v -> drawingView.undo());
        findViewById(R.id.btnRedo).setOnClickListener(v -> drawingView.redo());
        findViewById(R.id.btnShare).setOnClickListener(v -> shareDrawing());
        findViewById(R.id.btnToolbarMore).setOnClickListener(this::showOverflowPopup);
        findViewById(R.id.btnMenu).setOnClickListener(v ->
                Toast.makeText(this, "Menu de navigation", Toast.LENGTH_SHORT).show());
    }

    private void shareDrawing() {
        Bitmap bitmap = BitmapExporter.exportToBitmap(
                drawingView.getWidth(),
                drawingView.getHeight(),
                drawingView.getShapeManager().getShapes()
        );
        ShareManager.shareBitmap(this, bitmap);
    }

    private void showOverflowPopup(View anchor) {
        PopupMenu popup = new PopupMenu(this, anchor);
        popup.getMenu().add(0, 1, 0, "Tracer en pointilles (" + (settings.isDashed() ? "Active" : "Desactive") + ")");

        popup.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == 1) {
                settings.setDashed(!settings.isDashed());
            }
            return true;
        });
        popup.show();
    }

    private void showCustomColorDialog(boolean isStroke) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(isStroke ? "Couleur du contour" : "Couleur de remplissage");

        final EditText input = new EditText(this);
        input.setHint("#FF00FF (Hex)");
        int currentColor = isStroke ? settings.getStrokeColor() : settings.getFillColor();
        input.setText(String.format("#%06X", (0xFFFFFF & currentColor)));
        builder.setView(input);

        builder.setPositiveButton("OK", (dialog, which) -> {
            String val = input.getText().toString().trim();
            try {
                int color = android.graphics.Color.parseColor(val);
                if (isStroke) {
                    selectColor(color);
                } else {
                    selectFill(true, color);
                }
            } catch (Exception e) {
                Toast.makeText(this, "Format invalide", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Annuler", null);
        builder.show();
    }

    private void updateToolSelection(ToolType tool) {
        int active = 0xFF5C33A8;
        int inactive = 0xFF444444;

        btnLine.setBackgroundResource(tool == ToolType.LINE ? R.drawable.bg_tool_button_selected : R.drawable.bg_tool_button_unselected);
        txtLine.setTextColor(tool == ToolType.LINE ? active : inactive);
        imgLine.setColorFilter(tool == ToolType.LINE ? active : inactive);

        btnRectangle.setBackgroundResource(tool == ToolType.RECTANGLE ? R.drawable.bg_tool_button_selected : R.drawable.bg_tool_button_unselected);
        txtRectangle.setTextColor(tool == ToolType.RECTANGLE ? active : inactive);
        imgRectangle.setColorFilter(tool == ToolType.RECTANGLE ? active : inactive);

        btnEllipse.setBackgroundResource(tool == ToolType.ELLIPSE ? R.drawable.bg_tool_button_selected : R.drawable.bg_tool_button_unselected);
        txtEllipse.setTextColor(tool == ToolType.ELLIPSE ? active : inactive);
        imgEllipse.setColorFilter(tool == ToolType.ELLIPSE ? active : inactive);

        btnSelect.setBackgroundResource(tool == ToolType.SELECT ? R.drawable.bg_tool_button_selected : R.drawable.bg_tool_button_unselected);
        txtSelect.setTextColor(tool == ToolType.SELECT ? active : inactive);
        imgSelect.setColorFilter(tool == ToolType.SELECT ? active : inactive);
    }

    private void updateColorSelection(int strokeColor) {
        btnColorBlack.setBackgroundResource(strokeColor == 0xFF212121 ? R.drawable.bg_color_selected : 0);
        btnColorRed.setBackgroundResource(strokeColor == 0xFFE53935 ? R.drawable.bg_color_selected : 0);
        btnColorBlue.setBackgroundResource(strokeColor == 0xFF1E88E5 ? R.drawable.bg_color_selected : 0);
        btnColorGreen.setBackgroundResource(strokeColor == 0xFF43A047 ? R.drawable.bg_color_selected : 0);
        btnColorYellow.setBackgroundResource(strokeColor == 0xFFC107 ? R.drawable.bg_color_selected : 0);
        btnColorPurple.setBackgroundResource(strokeColor == 0xFF9C27B0 ? R.drawable.bg_color_selected : 0);
        btnColorWhite.setBackgroundResource(strokeColor == 0xFFFFFFFF ? R.drawable.bg_color_selected : 0);

        boolean isPreset = strokeColor == 0xFF212121 || strokeColor == 0xFFE53935 || strokeColor == 0xFF1E88E5 ||
                strokeColor == 0xFF43A047 || strokeColor == 0xFFC107 || strokeColor == 0xFF9C27B0 || strokeColor == 0xFFFFFFFF;
        btnColorCustom.setBackgroundResource(!isPreset ? R.drawable.bg_color_selected : R.drawable.bg_color_custom_btn);
    }

    private void updateFillSelection(boolean fillEnabled, int fillColor) {
        btnFillNone.setBackgroundResource(!fillEnabled ? R.drawable.bg_color_selected : 0);
        btnFillLightRed.setBackgroundResource(fillEnabled && fillColor == 0xFFFFCDD2 ? R.drawable.bg_color_selected : 0);
        btnFillLightBlue.setBackgroundResource(fillEnabled && fillColor == 0xFFBBDEFB ? R.drawable.bg_color_selected : 0);
        btnFillLightGreen.setBackgroundResource(fillEnabled && fillColor == 0xFFC8E6C9 ? R.drawable.bg_color_selected : 0);
        btnFillLightYellow.setBackgroundResource(fillEnabled && fillColor == 0xFFFFF9C4 ? R.drawable.bg_color_selected : 0);
        btnFillLightPurple.setBackgroundResource(fillEnabled && fillColor == 0xFFE1BEE7 ? R.drawable.bg_color_selected : 0);
        btnFillTransparent.setBackgroundResource(fillEnabled && fillColor == 0x80E0E0E0 ? R.drawable.bg_color_selected : 0);

        boolean isPreset = !fillEnabled || fillColor == 0xFFFFCDD2 || fillColor == 0xFFBBDEFB ||
                fillColor == 0xFFC8E6C9 || fillColor == 0xFFFFF9C4 || fillColor == 0xFFE1BEE7 || fillColor == 0x80E0E0E0;
        btnFillCustom.setBackgroundResource(fillEnabled && !isPreset ? R.drawable.bg_color_selected : R.drawable.bg_color_custom_btn);
    }

    private void updateBottomNavSelection(ToolType tool) {
        boolean isSelect = tool == ToolType.SELECT;
        int active = 0xFF5C33A8;
        int inactive = 0xFF444444;

        imgNavDraw.setColorFilter(isSelect ? inactive : active);
        txtNavDraw.setTextColor(isSelect ? inactive : active);
        txtNavDraw.setTypeface(null, isSelect ? Typeface.NORMAL : Typeface.BOLD);

        imgNavSelect.setColorFilter(isSelect ? active : inactive);
        txtNavSelect.setTextColor(isSelect ? active : inactive);
        txtNavSelect.setTypeface(null, isSelect ? Typeface.BOLD : Typeface.NORMAL);
    }
}
