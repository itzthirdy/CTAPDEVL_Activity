package com.example.kapecorner;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // The size the customer picked (Regular unless they tap another size)
    private String size = "Regular";
    private int price = 95;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView txtShop = findViewById(R.id.txtShop);
        TextView txtTagline = findViewById(R.id.txtTagline);
        TextView txtDrink = findViewById(R.id.txtDrink);
        TextView txtPrice = findViewById(R.id.txtPrice);
        Button btnSmall = findViewById(R.id.btnSmall);
        Button btnMedium = findViewById(R.id.btnMedium);
        Button btnLarge = findViewById(R.id.btnLarge);
        Button btnCancel = findViewById(R.id.btnCancel);
        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnCall = findViewById(R.id.btnCall);
        Button btnMap = findViewById(R.id.btnMap);

        // Pick a size: each Button sets the size and its price
        btnSmall.setOnClickListener(v -> pickSize("Regular", 95, txtPrice));
        btnMedium.setOnClickListener(v -> pickSize("Large", 115, txtPrice));
        btnLarge.setOnClickListener(v -> pickSize("Jumbo", 135, txtPrice));

        // Cancel: go back to Regular
        btnCancel.setOnClickListener(v -> {
            pickSize("Regular", 95, txtPrice);
            Toast.makeText(this, "Order cleared", Toast.LENGTH_SHORT).show();
        });

        // EXPLICIT Intent + passing data: open the Order Slip with the order
        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SlipActivity.class);
            intent.putExtra("shop", txtShop.getText().toString());
            intent.putExtra("tagline", txtTagline.getText().toString());
            intent.putExtra("drink", txtDrink.getText().toString());
            intent.putExtra("size", size);
            intent.putExtra("price", price);
            startActivity(intent);
        });

        // IMPLICIT Intent: open the dialer with the shop's sample number
        btnCall.setOnClickListener(v ->
                tryStart(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:09170001234"))));

        // IMPLICIT Intent: show the shop's place in a maps app
        btnMap.setOnClickListener(v -> tryStart(new Intent(Intent.ACTION_VIEW,
                Uri.parse("geo:0,0?q=Sampaloc+Manila"))));
    }

    // Save the chosen size and price, and show them on the screen
    private void pickSize(String newSize, int newPrice, TextView txtPrice) {
        size = newSize;
        price = newPrice;
        txtPrice.setText(newSize + ", ₱" + newPrice);
    }

    // Start an implicit Intent safely: show a message if no app can do it
    private void tryStart(Intent i) {
        try {
            startActivity(i);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No app found", Toast.LENGTH_SHORT).show();
        }
    }
}
