package com.example.medicinereminder;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class AddMedicineActivity extends AppCompatActivity {

    EditText medicineNameInput;
    EditText medicineTimeInput;

    CheckBox takenTodayCheckBox;

    Button saveMedicineButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_medicine);

        medicineNameInput = findViewById(R.id.taskNameInput);
        medicineTimeInput = findViewById(R.id.subjectInput);

        takenTodayCheckBox = findViewById(R.id.importantCheckBox);

        saveMedicineButton = findViewById(R.id.saveTaskButton);

        saveMedicineButton.setOnClickListener(view -> {

            String medicineName = medicineNameInput.getText().toString().trim();
            String medicineTime = medicineTimeInput.getText().toString().trim();
            boolean takenToday = takenTodayCheckBox.isChecked();

            if (medicineName.isEmpty()) {
                medicineNameInput.setError("Please enter medicine name");
                return;
            }

            if (medicineTime.isEmpty()) {
                medicineTime = "Morning";
            }

            Intent intent = new Intent();

            intent.putExtra("medicineName", medicineName);
            intent.putExtra("medicineTime", medicineTime);
            intent.putExtra("medicineTaken", takenToday);

            setResult(RESULT_OK, intent);

            finish();

        });

    }
}