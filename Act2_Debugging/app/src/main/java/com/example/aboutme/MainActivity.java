package com.example.aboutme;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "Lifecycle";
    private int count = 0;
    private TextView txtTaps;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        txtTaps = findViewById(R.id.txtTaps);
        Log.d(TAG, "onCreate called");

        txtTaps.setText("Taps: " + count);

        Button btnTap = findViewById(R.id.btnTap);
        Button btnReset = findViewById(R.id.btnReset);

        btnTap.setOnClickListener(v -> {
            count = count + 1;
            txtTaps.setText("Taps: " + count);
            Log.d(TAG, "Tap pressed");
        });

        btnReset.setOnClickListener(v -> {
            count = 0;
            txtTaps.setText("Taps: " + count);
            Log.d(TAG, "Reset pressed");
        });
    }
}