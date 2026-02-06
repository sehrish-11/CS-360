package com.example.listycitylab3;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ListView;

import com.example.listycitylab3.AddCityFragment;
import com.example.listycitylab3.City;
import com.example.listycitylab3.CityArrayAdapter;
import com.example.listycitylab3.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity
        implements AddCityFragment.AddCityDialogListener {

    private ArrayList<City> dataList;
    private ListView cityList;
    private CityArrayAdapter cityAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initial data
        String[] cities = { "Edmonton", "Vancouver", "Toronto" };
        String[] provinces = { "AB", "BC", "ON" };

        dataList = new ArrayList<>();
        for (int i = 0; i < cities.length; i++) {
            dataList.add(new City(cities[i], provinces[i]));
        }

        // Setup ListView
        cityList = findViewById(R.id.city_list);
        cityAdapter = new CityArrayAdapter(this, dataList);
        cityList.setAdapter(cityAdapter);

        // Edit existing city on click
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            City city = dataList.get(position);
            AddCityFragment fragment = AddCityFragment.newInstance(city);
            fragment.show(getSupportFragmentManager(), "EDIT_CITY");
        });

        // Add new city on FAB click
        FloatingActionButton addButton = findViewById(R.id.button_add_city);
        addButton.setOnClickListener(v -> {
            // Open AddCityFragment with empty fields
            new AddCityFragment().show(getSupportFragmentManager(), "ADD_CITY");
        });
    }

    // Add a new city
    @Override
    public void addCity(City city) {
        cityAdapter.add(city);
    }

    // Update ListView after editing a city
    @Override
    public void updateCity() {
        cityAdapter.notifyDataSetChanged();
    }
}

