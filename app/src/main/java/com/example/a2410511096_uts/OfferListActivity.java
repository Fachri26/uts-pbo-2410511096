package com.example.a2410511096_uts;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class OfferListActivity extends AppCompatActivity {

    LinearLayout layoutOfferContainer;
    OfferItem offerItem;
    RequestItem requestItem;

    ImageButton btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offer_list);
        btnBack = findViewById(R.id.btnBack);

        layoutOfferContainer = findViewById(R.id.layoutOfferContainer);

        requestItem = getIntent().getParcelableExtra("request_data");

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        showAllOffers();

    }

    private void showAllOffers() {

        for (final OfferItem item : requestItem.getOfferList()) {

            TextView tvOffer = new TextView(this);
            tvOffer.setText(
                    "Penjual: " + item.getSellerName() +
                            "\nHarga: Rp " + item.getOfferPrice() +
                            "\nKondisi: " + item.getCondition()
            );
            tvOffer.setTextSize(18);
            tvOffer.setPadding(0, 20, 0, 20);

            Button btnCall = new Button(this);
            btnCall.setText("Hubungi Penjual");

            btnCall.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(Intent.ACTION_DIAL);
                    intent.setData(Uri.parse("tel:" + item.getPhoneNumber()));
                    startActivity(intent);
                }
            });

            layoutOfferContainer.addView(tvOffer);
            layoutOfferContainer.addView(btnCall);
        }
    }
}