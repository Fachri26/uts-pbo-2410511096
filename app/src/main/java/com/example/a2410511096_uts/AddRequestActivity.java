package com.example.a2410511096_uts;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class AddRequestActivity extends AppCompatActivity {

    EditText edtItemName, edtCategory, edtBudget, edtDescription;
    Button btnSave;
    ImageButton btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_request);

        edtItemName = findViewById(R.id.edtItemName);
        edtCategory = findViewById(R.id.edtCategory);
        edtBudget = findViewById(R.id.edtBudget);
        edtDescription = findViewById(R.id.edtDescription);
        btnSave = findViewById(R.id.btnSave);
        btnBack = findViewById(R.id.btnBack);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveRequest();
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void saveRequest() {
        String itemName = edtItemName.getText().toString();
        String category = edtCategory.getText().toString();
        String budgetText = edtBudget.getText().toString();
        String description = edtDescription.getText().toString();

        if (itemName.isEmpty() || category.isEmpty() || budgetText.isEmpty()) {
            return;
        }

        double budget = Double.parseDouble(budgetText);

        RequestItem item = new RequestItem(itemName, category, budget, description);
        GlobalData.requestList.add(item);

        Intent resultIntent = new Intent();
        resultIntent.putExtra("request_data", item);

        setResult(RESULT_OK, resultIntent);
        finish();
    }
}