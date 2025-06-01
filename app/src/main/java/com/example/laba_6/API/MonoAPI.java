package com.example.laba_6.API;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface MonoAPI {
    @GET("/bank/currency")
    public Call<List<Currency>> getCurrencies();
}
