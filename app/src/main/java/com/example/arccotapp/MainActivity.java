package com.example.arccotapp;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity implements GestureDetector.OnGestureListener {

    private EditText etInput;
    private TextView tvResult;
    private Spinner spinnerUnits;
    private CheckBox cbPrecision;
    private GestureDetector gestureDetector;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etInput = findViewById(R.id.etInput);
        tvResult = findViewById(R.id.tvResult);
        spinnerUnits = findViewById(R.id.spinnerUnits);
        cbPrecision = findViewById(R.id.cbPrecision);
        Button btnCalculate = findViewById(R.id.btnCalculate);
        Button btnGoToSecond = findViewById(R.id.btnGoToSecond);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.angle_units,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerUnits.setAdapter(adapter);

        btnCalculate.setOnClickListener(v -> {
            animateButton(v);
            calculateArccot();
        });

        btnGoToSecond.setOnClickListener(v -> openSecondScreen());

        cbPrecision.setOnCheckedChangeListener((buttonView, isChecked) ->
                Toast.makeText(this, isChecked ? "Точность: 4 знака" : "Точность: 2 знака", Toast.LENGTH_SHORT).show()
        );

        gestureDetector = new GestureDetector(this, this);
    }

    private void calculateArccot() {
        String input = etInput.getText().toString().trim();

        if (input.isEmpty()) {
            tvResult.setText("Ошибка: введите число");
            return;
        }

        double x;
        try {
            x = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            tvResult.setText("Ошибка: некорректный формат числа");
            return;
        }

        if (x == 0) {
            tvResult.setText("Ошибка: деление на ноль (x не может быть 0)");
            return;
        }

        if (x < 0) {
            tvResult.setText("Ошибка: число должно быть больше 0");
            return;
        }

        double result = Math.atan(1.0 / x);
        String unit = spinnerUnits.getSelectedItem().toString();

        if (unit.equals("Градусы")) {
            result = Math.toDegrees(result);
        }

        String format = cbPrecision.isChecked() ? "%.4f" : "%.2f";
        String formattedResult = String.format(Locale.getDefault(), format, result);
        String unitSymbol = unit.equals("Градусы") ? "°" : " рад";

        tvResult.setText("arccot(" + x + ") = " + formattedResult + unitSymbol);
    }

    private void openSecondScreen() {
        Intent intent = new Intent(MainActivity.this, SecondActivity.class);
        intent.putExtra("result", tvResult.getText().toString());
        try {
            double x = Double.parseDouble(etInput.getText().toString().trim());
            intent.putExtra("x_value", x);
        } catch (Exception ignored) {}
        startActivity(intent);
    }


    private void animateButton(View view) {
        ObjectAnimator animator = ObjectAnimator.ofFloat(view, "translationY", 0f, -30f, 0f);
        animator.setDuration(500);
        animator.start();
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
        if (e1 == null || e2 == null) return false;

        if (e1.getX() - e2.getX() > 100) {
            openSecondScreen();
            return true;
        }
        if (e2.getX() - e1.getX() > 100) {
            Toast.makeText(this, "Свайп вправо", Toast.LENGTH_SHORT).show();
            return true;
        }
        return false;
    }
}
