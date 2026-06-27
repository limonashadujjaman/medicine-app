package com.example.medicinereminder;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailsActivity extends AppCompatActivity {

    TextView medicineNameText;
    TextView medicineTimeText;
    TextView medicineStatusText;

    Button returnButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        medicineNameText = findViewById(R.id.detailTaskName);
        medicineTimeText = findViewById(R.id.detailSubject);
        medicineStatusText = findViewById(R.id.detailStatus);

        returnButton = findViewById(R.id.backButton);

        String medicineName = getIntent().getStringExtra("medicineName");
        String medicineTime = getIntent().getStringExtra("medicineTime");
        boolean medicineTaken = getIntent().getBooleanExtra("medicineTaken", false);

        medicineNameText.setText(medicineName);
        medicineTimeText.setText("Take Medicine: " + medicineTime);

        if (medicineTaken) {
            medicineStatusText.setText("Today's Status: Already Taken");
        } else {
            medicineStatusText.setText("Today's Status: Pending");
        }

        returnButton.setOnClickListener(v -> finish());
    }
}