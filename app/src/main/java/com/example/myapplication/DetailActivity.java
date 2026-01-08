package com.example.myapplication;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.myapplication.models.Country;

import java.text.NumberFormat;
import java.util.Locale;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Country country = (Country) getIntent().getSerializableExtra("country_data");

        if (country != null) {
            TextView tvName = findViewById(R.id.tv_detail_country_name);
            ImageView ivFlag = findViewById(R.id.iv_flag);
            TextView tvRegion = findViewById(R.id.tv_detail_region_value);
            TextView tvPopulation = findViewById(R.id.tv_detail_population_value);
            TextView tvCapital = findViewById(R.id.tv_detail_capital_value);

            tvName.setText(country.getCommonName());
            tvRegion.setText(country.region);
            tvCapital.setText(country.getCapitalName());

            String formattedPopulation = NumberFormat.getInstance(Locale.US).format(country.population);
            tvPopulation.setText(formattedPopulation);

            if (country.getFlagPngUrl() != null) {
                Glide.with(this)
                        .load(country.getFlagPngUrl())
                        .into(ivFlag);
            }
        }
    }
}