package com.example.studenttaskmanager;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Button addMedicineButton;
    ListView medicineListView;

    ArrayList<Medicine> medicineItems;
    MedicineListAdapter medicineListAdapter;

    public static final int ADD_MEDICINE_REQUEST = 10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        addMedicineButton = findViewById(R.id.openAddTaskButton);
        medicineListView = findViewById(R.id.taskListView);

        medicineItems = new ArrayList<>();

        medicineItems.add(new Medicine("Napa Extra", "Morning after breakfast", false));
        medicineItems.add(new Medicine("Vitamin C", "After lunch", true));
        medicineItems.add(new Medicine("Cetirizine", "Night before sleep", false));

        medicineListAdapter = new MedicineListAdapter();
        medicineListView.setAdapter(medicineListAdapter);

        addMedicineButton.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, AddTaskActivity.class);
            startActivityForResult(intent, ADD_MEDICINE_REQUEST);
        });

        medicineListView.setOnItemClickListener((parent, view, position, id) -> {
            Medicine selectedMedicine = medicineItems.get(position);

            Intent intent = new Intent(MainActivity.this, DetailsActivity.class);
            intent.putExtra("medicineName", selectedMedicine.name);
            intent.putExtra("medicineTime", selectedMedicine.time);
            intent.putExtra("medicineTaken", selectedMedicine.takenToday);
            startActivity(intent);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == ADD_MEDICINE_REQUEST && resultCode == RESULT_OK && data != null) {
            String name = data.getStringExtra("medicineName");
            String time = data.getStringExtra("medicineTime");
            boolean taken = data.getBooleanExtra("medicineTaken", false);

            Medicine newMedicine = new Medicine(name, time, taken);
            medicineItems.add(newMedicine);

            medicineListAdapter.notifyDataSetChanged();
        }
    }

    class Medicine {
        String name;
        String time;
        boolean takenToday;

        Medicine(String name, String time, boolean takenToday) {
            this.name = name;
            this.time = time;
            this.takenToday = takenToday;
        }
    }

    class MedicineListAdapter extends BaseAdapter {

        @Override
        public int getCount() {
            return medicineItems.size();
        }

        @Override
        public Object getItem(int position) {
            return medicineItems.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View oldView, ViewGroup parent) {
            View rowView = oldView;

            if (rowView == null) {
                rowView = LayoutInflater.from(MainActivity.this)
                        .inflate(R.layout.task_row, parent, false);
            }

            ImageView medicineIcon = rowView.findViewById(R.id.taskIcon);
            TextView medicineNameText = rowView.findViewById(R.id.taskTitleText);
            TextView medicineTimeText = rowView.findViewById(R.id.taskSubjectText);
            TextView medicineStatusText = rowView.findViewById(R.id.taskStatusText);

            Medicine medicine = medicineItems.get(position);

            medicineNameText.setText(medicine.name);
            medicineTimeText.setText("Time: " + medicine.time);

            if (medicine.takenToday) {
                medicineStatusText.setText("Today: Taken");
                medicineIcon.setImageResource(android.R.drawable.checkbox_on_background);
            } else {
                medicineStatusText.setText("Today: Not taken yet");
                medicineIcon.setImageResource(android.R.drawable.ic_menu_recent_history);
            }

            return rowView;
        }
    }
}