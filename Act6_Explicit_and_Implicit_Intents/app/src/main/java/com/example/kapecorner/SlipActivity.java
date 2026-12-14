package com.example.kapecorner;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SlipActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_slip);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // RECEIVE the data sent by MainActivity (same keys)
        Intent intent = getIntent();
        String shop = intent.getStringExtra("shop");
        String tagline = intent.getStringExtra("tagline");
        String drink = intent.getStringExtra("drink");
        String size = intent.getStringExtra("size");
        int price = intent.getIntExtra("price", 0);

        TextView txtSlipShop = findViewById(R.id.txtSlipShop);
        TextView txtSlipTagline = findViewById(R.id.txtSlipTagline);
        TextView txtSlip = findViewById(R.id.txtSlip);
        txtSlipShop.setText(shop);
        txtSlipTagline.setText(tagline);
        txtSlip.setText(drink + "\n"
                + "Size: " + size + "\n"
                + "Total: ₱" + price + "\n"
                + "Thank you for ordering!");

        // IMPLICIT Intent: share the order
        Button btnShare = findViewById(R.id.btnShare);
        btnShare.setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, "Craving milk tea! I just ordered a " + size + " " + drink
                    + " from " + shop + " (" + tagline + ") for ₱" + price + "!");
            startActivity(Intent.createChooser(share, "Share via"));
        });

        Button btnBack = findViewById(R.id.btnBack);   // Back to the shop
        btnBack.setOnClickListener(v -> finish());
    }
}
