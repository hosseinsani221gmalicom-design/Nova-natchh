package com.nova.notch;

import android.app.Service;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.os.Build;
import android.os.IBinder;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.TextView;
import android.graphics.drawable.GradientDrawable;

public class NotchOverlayService extends Service {

    private WindowManager windowManager;
    private TextView notchView;

    private static final String CHANNEL_ID = "nova_notch_service";

    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
        startForeground(1001, createNotification());
        showNotch();
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                CHANNEL_ID,
                "NOVA NOTCH",
                NotificationManager.IMPORTANCE_LOW
            );

            NotificationManager manager =
                getSystemService(NotificationManager.class);

            manager.createNotificationChannel(channel);
        }
    }

    private Notification createNotification() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            return new Notification.Builder(this, CHANNEL_ID)
                .setContentTitle("NOVA NOTCH فعال است")
                .setContentText("سرویس ناچ شناور در حال اجراست")
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .build();
        }

        return new Notification.Builder(this)
            .setContentTitle("NOVA NOTCH فعال است")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .build();
    }

    private void showNotch() {
        windowManager = (WindowManager) getSystemService(
            Context.WINDOW_SERVICE
        );

        notchView = new TextView(this);
        notchView.setText("◉  NOVA");
        notchView.setTextColor(Color.WHITE);
        notchView.setTextSize(13);
        notchView.setGravity(Gravity.CENTER);

        GradientDrawable background = new GradientDrawable();
        background.setColor(Color.rgb(8, 8, 12));
        background.setCornerRadius(100);
        background.setStroke(3, Color.rgb(0, 220, 180));

        notchView.setBackground(background);

        int type;

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            type = WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY;
        } else {
            type = WindowManager.LayoutParams.TYPE_PHONE;
        }

        WindowManager.LayoutParams params =
            new WindowManager.LayoutParams(
                dp(145),
                dp(42),
                type,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                    | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
                PixelFormat.TRANSLUCENT
            );

        params.gravity = Gravity.TOP | Gravity.CENTER_HORIZONTAL;
        params.y = dp(8);

        windowManager.addView(notchView, params);
    }

    private int dp(int value) {
        return (int) (value * getResources()
            .getDisplayMetrics().density);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        if (windowManager != null && notchView != null) {
            try {
                windowManager.removeView(notchView);
            } catch (Exception ignored) {
            }
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
