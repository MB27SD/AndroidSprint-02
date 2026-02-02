package com.example.listycity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;
    Button addButton;
    Button deleteButton;
    Button confirmButton;
    EditText inputCity;
    int selected = -1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityList = findViewById(R.id.city_list);
        addButton = findViewById(R.id.add_button);
        deleteButton = findViewById(R.id.delete_button);
        confirmButton = findViewById(R.id.confirm_button);
        inputCity = findViewById(R.id.input_city);

        String []cities = {"Edmonton", "Vancouver", "Moscow", "Sydney", "Berlin", "Vienna", "Tokyo", "Beijing", "Osaka", "New Delhi"};
        dataList = new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));

        // Remains greyed when selected
        cityAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_activated_1, dataList);
        cityList.setAdapter(cityAdapter);
        cityList.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        // Add Button
        addButton.setOnClickListener(view ->
        {
            inputCity.setVisibility(View.VISIBLE);
            confirmButton.setVisibility(View.VISIBLE);
            inputCity.requestFocus();
        });

        // Select
        cityList.setOnItemClickListener((parent, view, position, id) ->
        {
            if (selected == position) {
                cityList.clearChoices();
                cityAdapter.notifyDataSetChanged();
                selected = -1;
            }
            else {
                selected = position;
                cityList.setItemChecked(position, true);
            }
        });

        // Delete Button
        deleteButton.setOnClickListener(view ->
        {
            if (selected != -1) {
                dataList.remove(selected);
                cityAdapter.notifyDataSetChanged();
                cityList.clearChoices();
                selected = -1;
            }
        });

        // Confirm Button
        confirmButton.setOnClickListener(view ->
        {
            String city = String.valueOf(inputCity.getText());
            dataList.add(city);
            cityAdapter.notifyDataSetChanged();
            inputCity.setText("");
            inputCity.setVisibility(View.GONE);
            confirmButton.setVisibility(View.GONE);
        });
    }
}