package com.example.a2410511096_uts;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class SellerHomeActivity extends AppCompatActivity {

    LinearLayout layoutSellerContainer;
    ImageButton btnBack;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seller_home);

        layoutSellerContainer = findViewById(R.id.layoutSellerContainer);
        btnBack = findViewById(R.id.btnBack);


        for (RequestItem item : GlobalData.requestList) {
            createRequestButton(item);
        }

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void createRequestButton(final RequestItem item) {
        Button button = new Button(this);
        button.setText(item.getItemName() + "\nBudget: Rp " + item.getBudget());

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SellerHomeActivity.this, RequestDetailActivity.class);
                intent.putExtra("request_data", item);
                startActivity(intent);
            }
        });

        layoutSellerContainer.addView(button);
    }
}