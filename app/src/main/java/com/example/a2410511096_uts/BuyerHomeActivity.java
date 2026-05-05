package com.example.a2410511096_uts;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class BuyerHomeActivity extends AppCompatActivity {

    Button btnAddRequest;
    LinearLayout layoutRequestContainer;

    static final int REQUEST_CODE_ADD = 101;
    ImageButton btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buyer_home);

        btnAddRequest = findViewById(R.id.btnAddRequest);
        btnBack = findViewById(R.id.btnBack);
        layoutRequestContainer = findViewById(R.id.layoutRequestContainer);

        btnAddRequest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(BuyerHomeActivity.this, AddRequestActivity.class);
                startActivityForResult(intent, REQUEST_CODE_ADD);
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE_ADD && resultCode == RESULT_OK) {
            displayRequests();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        displayRequests();
    }


    private void displayRequests() {
        layoutRequestContainer.removeAllViews();

        for (final RequestItem item : GlobalData.requestList) {

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(30, 24, 30, 24);
            card.setBackground(getDrawable(R.drawable.rounded_card));
            card.setElevation(6f);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 0, 0, 20);
            card.setLayoutParams(params);

            TextView tvName = new TextView(this);
            tvName.setText(item.getItemName());
            tvName.setTextSize(18);
            tvName.setTextColor(getResources().getColor(R.color.textDark));
            tvName.setTypeface(null, android.graphics.Typeface.BOLD);

            TextView tvBudget = new TextView(this);
            tvBudget.setText("Budget: Rp " + item.getBudget());
            tvBudget.setTextSize(14);
            tvBudget.setTextColor(getResources().getColor(R.color.textDark));
            tvBudget.setAlpha(0.7f);
            tvBudget.setPadding(0, 6, 0, 0);

            card.addView(tvName);
            card.addView(tvBudget);

            card.setOnClickListener(v -> {
                Intent intent = new Intent(BuyerHomeActivity.this, OfferListActivity.class);
                intent.putExtra("request_data", item);
                startActivity(intent);
            });

            layoutRequestContainer.addView(card);

        }
    }
}
