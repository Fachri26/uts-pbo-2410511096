package com.example.a2410511096_uts;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;

public class RequestDetailActivity extends AppCompatActivity {

    TextView tvItemName, tvCategory, tvBudget, tvDescription;
    Button btnOffer, btnContact;
    RequestItem requestItem;
    ImageButton btnBack;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_detail);

        tvItemName = findViewById(R.id.tvItemName);
        tvCategory = findViewById(R.id.tvCategory);
        tvBudget = findViewById(R.id.tvBudget);
        tvDescription = findViewById(R.id.tvDescription);
        btnOffer = findViewById(R.id.btnOffer);
        btnContact = findViewById(R.id.btnContact);
        btnBack = findViewById(R.id.btnBack);

        requestItem = getIntent().getParcelableExtra("request_data");

        tvItemName.setText(requestItem.getItemName());
        tvCategory.setText("Kategori: " + requestItem.getCategory());
        tvBudget.setText("Budget: Rp " + requestItem.getBudget());
        tvDescription.setText("Deskripsi: " + requestItem.getDescription());

        btnOffer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(RequestDetailActivity.this, OfferPriceActivity.class);
                intent.putExtra("request_data", requestItem);
                startActivity(intent);
            }
        });
                btnContact.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Intent intent = new Intent(Intent.ACTION_DIAL);
                        intent.setData(Uri.parse("tel:081234567890"));
                        startActivity(intent);
                    }
                });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}