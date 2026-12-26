package com.nova.notch;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    private TextView makeText(String text, int size, int color) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setGravity(Gravity.CENTER);
        return view;
    }

    private Button makeButton(String text) {
        Button button = new Button(this);
        button.setText(text);
        return button;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(dp(24), dp(30), dp(24), dp(30));
        root.setBackgroundColor(Color.rgb(10, 12, 20));

        TextView title = makeText("NOVA NOTCH", 28, Color.WHITE);
        root.addView(title);

        TextView subtitle = makeText(
            "ناچ هوشمند و شناور اندروید",
            15,
            Color.LTGRAY
        );
        root.addView(subtitle);

        View space = new View(this);
        root.addView(space, new LinearLayout.LayoutParams(1, dp(35)));

        Button permissionButton = makeButton("فعال‌سازی مجوز نمایش روی برنامه‌ها");
        root.addView(permissionButton);

        Button startButton = makeButton("روشن کردن NOVA NOTCH");
        root.addView(startButton);

        Button stopButton = makeButton("خاموش کردن NOVA NOTCH");
        root.addView(stopButton);

        TextView status = makeText(
            "وضعیت: آماده",
            14,
            Color.rgb(0, 220, 180)
        );

        LinearLayout.LayoutParams statusParams =
            new LinearLayout.LayoutParams(-1, dp(65));

        root.addView(status, statusParams);

        permissionButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + getPackageName())
            );
            startActivity(intent);
        });

        startButton.setOnClickListener(v -> {
            if (!Settings.canDrawOverlays(this)) {
                status.setText("ابتدا مجوز نمایش روی برنامه‌ها را فعال کن");
                return;
            }

            Intent intent = new Intent(this, NotchOverlayService.class);
            startForegroundService(intent);
            status.setText("وضعیت: فعال");
        });

        stopButton.setOnClickListener(v -> {
            stopService(new Intent(this, NotchOverlayService.class));
            status.setText("وضعیت: خاموش");
        });

        setContentView(root);
    }
}
