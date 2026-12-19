package com.example.arccotapp;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

public class ArccotGraphView extends View {

    private Paint axisPaint;
    private Paint graphPaint;
    private Paint pointPaint;
    private Paint textPaint;
    private double highlightX = -1; // Точка пользователя (если > 0)

    public ArccotGraphView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        axisPaint = new Paint();
        axisPaint.setColor(Color.DKGRAY);
        axisPaint.setStrokeWidth(4f);

        graphPaint = new Paint();
        graphPaint.setColor(Color.BLUE);
        graphPaint.setStrokeWidth(6f);
        graphPaint.setStyle(Paint.Style.STROKE);
        graphPaint.setAntiAlias(true);

        pointPaint = new Paint();
        pointPaint.setColor(Color.RED);
        pointPaint.setStyle(Paint.Style.FILL);
        pointPaint.setAntiAlias(true);

        textPaint = new Paint();
        textPaint.setColor(Color.BLACK);
        textPaint.setTextSize(34f);
        textPaint.setAntiAlias(true);
    }

    public void setHighlightX(double x) {
        this.highlightX = x;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int width = getWidth();
        int height = getHeight();
        float pad = 70f;

        float graphW = width - 2 * pad;
        float graphH = height - 2 * pad;

        canvas.drawLine(pad, height - pad, width - pad, height - pad, axisPaint); // Ось X
        canvas.drawLine(pad, pad, pad, height - pad, axisPaint); // Ось Y

        canvas.drawText("0", pad - 30, height - pad + 35, textPaint);
        canvas.drawText("x", width - pad + 15, height - pad + 10, textPaint);
        canvas.drawText("π/2", pad - 60, pad + 20, textPaint);
        canvas.drawText("y = arccot(x)", width / 2f - 80, pad - 15, textPaint);

        double maxX = 10.0;
        double maxY = Math.PI / 2.0; // максимум при x -> 0+ равен π/2

        Path path = new Path();
        boolean first = true;

        for (double x = 0.05; x <= maxX; x += 0.1) {
            double y = Math.atan(1.0 / x);
            float px = (float) (pad + (x / maxX) * graphW);
            float py = (float) (height - pad - (y / maxY) * graphH);

            if (first) {
                path.moveTo(px, py);
                first = false;
            } else {
                path.lineTo(px, py);
            }
        }
        canvas.drawPath(path, graphPaint);

        if (highlightX > 0 && highlightX <= maxX) {
            double y = Math.atan(1.0 / highlightX);
            float px = (float) (pad + (highlightX / maxX) * graphW);
            float py = (float) (height - pad - (y / maxY) * graphH);

            canvas.drawCircle(px, py, 14f, pointPaint);
            canvas.drawText("Ваша точка", px + 18, py - 10, textPaint);
        }
    }
}
