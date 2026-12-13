package com.fontscale.app;

import android.app.Activity;
import android.os.Bundle;
import android.provider.Settings;
import android.content.Intent;
import android.net.Uri;
import android.widget.*;

public class MainActivity extends Activity {

    TextView valueText;
    SeekBar scaleBar;

    private int selectedValue = 50;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(35, 50, 35, 35);

        TextView title = new TextView(this);
        title.setText("Font Scale 1–100");
        title.setTextSize(26);
        layout.addView(title);

        valueText = new TextView(this);
        valueText.setTextSize(22);
        layout.addView(valueText);

        scaleBar = new SeekBar(this);
        scaleBar.setMax(99);
        scaleBar.setProgress(49);
        layout.addView(scaleBar);

        Button permissionButton = new Button(this);
        permissionButton.setText("Allow Settings Permission");
        layout.addView(permissionButton);

        permissionButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                Settings.ACTION_MANAGE_WRITE_SETTINGS,
                Uri.parse("package:" + getPackageName())
            );
            startActivity(intent);
        });

        scaleBar.setOnSeekBarChangeListener(
            new SeekBar.OnSeekBarChangeListener() {

                public void onProgressChanged(
                    SeekBar bar, int progress, boolean fromUser) {

                    selectedValue = progress + 1;
                    valueText.setText(
                        "Font Size: " + selectedValue + " / 100"
                    );
                }

                public void onStartTrackingTouch(SeekBar bar) {}

                public void onStopTrackingTouch(SeekBar bar) {
                    applyFontScale();
                }
            }
        );

        Button applyButton = new Button(this);
        applyButton.setText("Apply");
        layout.addView(applyButton);

        applyButton.setOnClickListener(v -> applyFontScale());

        setContentView(layout);
        valueText.setText("Font Size: 50 / 100");
    }

    private void applyFontScale() {
        if (!Settings.System.canWrite(this)) {
            Toast.makeText(this,
                "Please allow settings permission",
                Toast.LENGTH_SHORT).show();
            return;
        }

        float size = 0.5f + (selectedValue - 1) * (1.5f / 99f);

        boolean success = Settings.System.putFloat(
            getContentResolver(),
            Settings.System.FONT_SCALE,
            size
        );

        Toast.makeText(this,
            success ? "Font size applied" : "Could not apply font size",
            Toast.LENGTH_SHORT).show();
    }
}
