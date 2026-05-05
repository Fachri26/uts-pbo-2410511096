package com.example.a2410511096_uts;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ModeSelectionActivity extends AppCompatActivity implements View.OnClickListener {

    View btnBuyer, btnSeller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mode_selection);

        btnBuyer = findViewById(R.id.btnBuyer);
        btnSeller = findViewById(R.id.btnSeller);

        btnBuyer.setOnClickListener(this);
        btnSeller.setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnBuyer) {
            Intent intent = new Intent(this, BuyerHomeActivity.class);
            startActivity(intent);
        } else if (v.getId() == R.id.btnSeller) {
            Intent intent = new Intent(this, SellerHomeActivity.class);
            startActivity(intent);
        }
    }
}