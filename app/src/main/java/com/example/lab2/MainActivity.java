package com.example.lab2;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;
    int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityList = findViewById(R.id.city_list);

        String[] cities = {"Edmonton", "Vancouver", "Moscow", "Sydney", "Berlin", "Vienna", "Tokyo", "Beijing", "Osaka", "New Delhi" };

        dataList = new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));

        cityAdapter = new ArrayAdapter<>(this, R.layout.content, dataList);
        cityList.setAdapter(cityAdapter);



        // 1. Handle selection
        cityList.setOnItemClickListener((adapterView, view, position, id) -> selectedPosition = position);

        // 2. Handle Add City
        Button addCityButton = findViewById(R.id.add_city_button);
        addCityButton.setOnClickListener(v -> {
            final EditText editText = new EditText(this);
            new android.app.AlertDialog.Builder(this)
                    .setTitle("Add City")
                    .setView(editText)
                    .setPositiveButton("CONFIRM", (dialog, which) -> {
                        String cityName = editText.getText().toString();
                        if (!cityName.isEmpty()) {
                            dataList.add(cityName);
                            cityAdapter.notifyDataSetChanged();
                        }
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });

        // 3. Handle Delete City
        Button deleteCityButton = findViewById(R.id.delete_city_button);
        deleteCityButton.setOnClickListener(v -> {
            if (selectedPosition != -1) {
                dataList.remove(selectedPosition);
                cityAdapter.notifyDataSetChanged();
                selectedPosition = -1; // Reset selection
            }
        });
    }

}

