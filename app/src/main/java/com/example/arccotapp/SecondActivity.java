package com.example.arccotapp;

import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity implements GestureDetector.OnGestureListener {

    private GestureDetector gestureDetector;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvSecond = findViewById(R.id.tvSecond);
        ArccotGraphView graphView = findViewById(R.id.graphView);
        Button btnBack = findViewById(R.id.btnBack);

        String result = getIntent().getStringExtra("result");
        if (result != null && !result.isEmpty()) {
            tvSecond.setText("Результат: " + result);
        }

        double xValue = getIntent().getDoubleExtra("x_value", -1);
        if (xValue > 0) {
            graphView.setHighlightX(xValue);
        }

        btnBack.setOnClickListener(v -> finish());

        gestureDetector = new GestureDetector(this, this);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        return gestureDetector.onTouchEvent(event) || super.onTouchEvent(event);
    }

    @Override
    public boolean onDown(MotionEvent e) {
        return true;
    }

    @Override
    public void onShowPress(MotionEvent e) {}

    @Override
    public boolean onSingleTapUp(MotionEvent e) {
        return false;
    }

    @Override
    public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
        return false;
    }

    @Override
    public void onLongPress(MotionEvent e) {}

    @Override
    public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
        if (e1 != null && e2 != null && e2.getX() - e1.getX() > 100) {
            finish();
            return true;
        }
        return false;
    }
}
