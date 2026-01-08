package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.adapters.CountryAdapter;
import com.example.myapplication.models.Country;
import com.example.myapplication.network.RestCountriesService;

import java.util.List;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity implements CountryAdapter.OnCountryListener {

    private EditText editTextCountry;
    private Button btnSearch;
    private RecyclerView recyclerView;
    private CountryAdapter adapter;
    private RestCountriesService apiService;

    private static final String BASE_URL = "https://restcountries.com/v3.1/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextCountry = findViewById(R.id.edt_country_search);
        btnSearch = findViewById(R.id.btn_search);
        recyclerView = findViewById(R.id.rv_country_list);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CountryAdapter(this, this);
        recyclerView.setAdapter(adapter);

        setupRetrofit();

        btnSearch.setOnClickListener(v -> searchAndFetch());

        editTextCountry.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH || actionId == EditorInfo.IME_ACTION_DONE) {
                searchAndFetch();
                return true;
            }
            return false;
        });
    }

    private void setupRetrofit() {
        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BODY);

        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(logging)
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(RestCountriesService.class);
    }

    private void searchAndFetch() {
        String query = editTextCountry.getText().toString().trim();
        if (TextUtils.isEmpty(query)) {
            Toast.makeText(this, "Please enter a country name", Toast.LENGTH_SHORT).show();
            adapter.setCountries(null);
        } else {
            fetchCountryByName(query);
        }
    }

    private void fetchCountryByName(String name) {
        Call<List<Country>> call = apiService.getByName(name);

        call.enqueue(new Callback<List<Country>>() {
            @Override
            public void onResponse(Call<List<Country>> call, retrofit2.Response<List<Country>> response) {
                if (!response.isSuccessful()) {
                    Toast.makeText(MainActivity.this, "Search failed. Code: " + response.code(), Toast.LENGTH_LONG).show();
                    adapter.setCountries(null);
                    return;
                }

                if (response.body() == null || response.body().isEmpty()) {
                    Toast.makeText(MainActivity.this, "No country found for: " + name, Toast.LENGTH_LONG).show();
                    adapter.setCountries(null);
                    return;
                }

                List<Country> results = response.body();
                adapter.setCountries(results);
            }

            @Override
            public void onFailure(Call<List<Country>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Request failed: " + t.getMessage(), Toast.LENGTH_LONG).show();
                adapter.setCountries(null);
            }
        });
    }

    @Override
    public void onCountryClick(Country country) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra("country_data", country);
        startActivity(intent);
    }
}