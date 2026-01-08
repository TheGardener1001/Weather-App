package com.example.myapplication.network;

import com.example.myapplication.models.Country;
import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Headers;

public interface RestCountriesService {

    @Headers("Accept: application/json")
    @GET("name/{name}")
    Call<List<Country>> getByName(@Path("name") String name);
}