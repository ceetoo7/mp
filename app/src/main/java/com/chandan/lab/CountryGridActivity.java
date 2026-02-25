package com.chandan.lab;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.GridView;
import java.util.ArrayList;

public class CountryGridActivity extends AppCompatActivity {

    private GridView gridView;
    private ArrayList<Country> countryList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_country_grid);

        gridView = findViewById(R.id.gridView);
        countryList = new ArrayList<>();

        // Add 20 countries
        countryList.add(new Country("Nepal", R.drawable.nepal));
        countryList.add(new Country("USA", R.drawable.usa));
        countryList.add(new Country("India", R.drawable.india));
        countryList.add(new Country("UK", R.drawable.uk));
        countryList.add(new Country("Germany", R.drawable.germany));
        countryList.add(new Country("France", R.drawable.france));
        countryList.add(new Country("Canada", R.drawable.canada));
        countryList.add(new Country("China", R.drawable.china));
        countryList.add(new Country("Japan", R.drawable.japan));
        countryList.add(new Country("Australia", R.drawable.australia));
        countryList.add(new Country("Brazil", R.drawable.brazil));
        countryList.add(new Country("Russia", R.drawable.russia));
        countryList.add(new Country("Italy", R.drawable.italy));
        countryList.add(new Country("Spain", R.drawable.spain));
        countryList.add(new Country("Mexico", R.drawable.mexico));
        countryList.add(new Country("South Korea", R.drawable.south_korea));
        countryList.add(new Country("Argentina", R.drawable.argentina));
        countryList.add(new Country("Egypt", R.drawable.egypt));
        countryList.add(new Country("South Africa", R.drawable.south_africa));
        countryList.add(new Country("Turkey", R.drawable.turkey));


        CountryAdapter adapter = new CountryAdapter(this, countryList);
        gridView.setAdapter(adapter);
    }
}
