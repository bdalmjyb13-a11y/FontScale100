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

        scaleBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar bar, int progress, boolean fromUser) {
                int value = progress + 1;
                valueText.setText("Font Size: " + value + " / 100");
                if (Settings.System.canWrite(MainActivity.this)) {
                    float size = 0.5f + (value - 1) * (1.5f / 99f);
                    Settings.System.putFloat(
                        getContentResolver(),
                        Settings.System.FONT_SCALE,
                        size
                    );
                }
            }

            public void onStartTrackingTouch(SeekBar bar) {}
            public void onStopTrackingTouch(SeekBar bar) {}
        });

        setContentView(layout);
        valueText.setText("Font Size: 50 / 100");
    }
}
