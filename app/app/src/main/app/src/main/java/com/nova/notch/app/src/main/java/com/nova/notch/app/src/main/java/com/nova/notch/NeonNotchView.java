package com.nova.notch;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.view.View;

public class NeonNotchView extends View {

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF rect = new RectF();
    private float rotation = 0f;

    public NeonNotchView(Context context) {
        super(context);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(dp(3));
        setLayerType(View.LAYER_TYPE_SOFTWARE, null);
    }

    private float dp(float value) {
        return value * getResources().getDisplayMetrics().density;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float padding = dp(4);

        rect.set(
            padding,
            padding,
            getWidth() - padding,
            getHeight() - padding
        );

        int[] colors = {
            Color.CYAN,
            Color.BLUE,
            Color.MAGENTA,
            Color.CYAN
        };

        Shader shader = new LinearGradient(
            rotation,
            0,
            getWidth() - rotation,
            getHeight(),
            colors,
            null,
            Shader.TileMode.CLAMP
        );

        paint.setShader(shader);

        canvas.drawRoundRect(
            rect,
            dp(30),
            dp(30),
            paint
        );

        rotation += dp(2);

        if (rotation > getWidth()) {
            rotation = 0;
        }

        postInvalidateDelayed(30);
    }
}
