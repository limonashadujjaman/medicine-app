package com.example.medicinereminder;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    TextView titleText;
    Button addMedicineButton;
    ListView medicineListView;

    ArrayList<Medicine> medicineItems;
    MedicineListAdapter medicineListAdapter;

    public static final int ADD_MEDICINE_REQUEST = 10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        titleText = findViewById(R.id.titleText);
        addMedicineButton = findViewById(R.id.openAddTaskButton);
        medicineListView = findViewById(R.id.taskListView);

        setGreetingText();
        TextView dateText = findViewById(R.id.dateText);

        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM, yyyy", Locale.getDefault());
        dateText.setText(sdf.format(new Date()));
        medicineItems = new ArrayList<>();

        medicineItems.add(new Medicine("Napa Extra", "Morning after breakfast", false));
        medicineItems.add(new Medicine("Vitamin C", "After lunch", true));
        medicineItems.add(new Medicine("Cetirizine", "Night before sleep", false));

        medicineListAdapter = new MedicineListAdapter();
        medicineListView.setAdapter(medicineListAdapter);

        addMedicineButton.setOnClickListener(view -> {
            addMedicineButton.animate().scaleX(0.96f).scaleY(0.96f).setDuration(80)
                    .withEndAction(() -> {
                        addMedicineButton.animate().scaleX(1f).scaleY(1f).setDuration(80).start();
                        Intent intent = new Intent(MainActivity.this, AddMedicineActivity.class);
                        startActivityForResult(intent, ADD_MEDICINE_REQUEST);
                    }).start();
        });

        medicineListView.setOnItemClickListener((parent, view, position, id) -> {
            view.animate().scaleX(0.98f).scaleY(0.98f).setDuration(70)
                    .withEndAction(() -> {
                        view.animate().scaleX(1f).scaleY(1f).setDuration(70).start();

                        Medicine selectedMedicine = medicineItems.get(position);

                        Intent intent = new Intent(MainActivity.this, DetailsActivity.class);
                        intent.putExtra("medicineName", selectedMedicine.name);
                        intent.putExtra("medicineTime", selectedMedicine.time);
                        intent.putExtra("medicineTaken", selectedMedicine.takenToday);
                        startActivity(intent);
                    }).start();
        });
    }

    private void setGreetingText() {
        int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);

        if (hour < 12) {
            titleText.setText("Good Morning 👋");
        } else if (hour < 18) {
            titleText.setText("Good Afternoon ☀️");
        } else {
            titleText.setText("Good Evening 🌙");
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == ADD_MEDICINE_REQUEST && resultCode == RESULT_OK && data != null) {
            String name = data.getStringExtra("medicineName");
            String time = data.getStringExtra("medicineTime");
            boolean taken = data.getBooleanExtra("medicineTaken", false);

            medicineItems.add(new Medicine(name, time, taken));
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
                        .inflate(R.layout.medicine_row, parent, false);
            }

            TextView medicineIcon = rowView.findViewById(R.id.taskIcon);
            TextView medicineNameText = rowView.findViewById(R.id.taskTitleText);
            TextView medicineTimeText = rowView.findViewById(R.id.taskSubjectText);
            TextView medicineStatusText = rowView.findViewById(R.id.taskStatusText);

            Medicine medicine = medicineItems.get(position);

            medicineNameText.setText(medicine.name);
            medicineTimeText.setText("⏰ " + medicine.time);

            if (medicine.takenToday) {
                medicineIcon.setText("✅");
                medicineStatusText.setText("Taken Today");
                medicineStatusText.setTextColor(0xFF20BFA9);
            } else {
                medicineIcon.setText("💊");
                medicineStatusText.setText("Pending");
                medicineStatusText.setTextColor(0xFFFF8A00);
            }

            return rowView;
        }
    }
}