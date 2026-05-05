package com.example.a2410511096_uts;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class OfferPriceActivity extends AppCompatActivity {

    EditText edtSellerName, edtOfferPrice, edtCondition, edtPhone;
    Button btnSubmitOffer;
    ImageButton btnBack;

    RequestItem requestItem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offer_price);

        edtSellerName = findViewById(R.id.edtSellerName);
        edtOfferPrice = findViewById(R.id.edtOfferPrice);
        edtCondition = findViewById(R.id.edtCondition);
        edtPhone = findViewById(R.id.edtPhone);
        btnSubmitOffer = findViewById(R.id.btnSubmitOffer);
        btnBack = findViewById(R.id.btnBack);


        requestItem = getIntent().getParcelableExtra("request_data");

        btnSubmitOffer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveOffer();
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void saveOffer() {
        String sellerName = edtSellerName.getText().toString();
        String priceText = edtOfferPrice.getText().toString();
        String condition = edtCondition.getText().toString();
        String phone = edtPhone.getText().toString();

        if (sellerName.isEmpty() || priceText.isEmpty() || phone.isEmpty()) {
            return;
        }

        double offerPrice = Double.parseDouble(priceText);

        OfferItem offerItem = new OfferItem(
                sellerName,
                offerPrice,
                condition,
                phone
        );

        for (RequestItem item : GlobalData.requestList) {
            if (item.getRequestId() == requestItem.getRequestId()) {
                item.addOffer(offerItem);
                break;
            }
        }

        finish();
    }

}

