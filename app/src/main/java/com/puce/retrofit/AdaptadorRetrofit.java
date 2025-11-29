package com.puce.retrofit;

//import retrofit2.Retrofit;
//import retrofit2.converter.gson.GsonConverterFactory;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class AdaptadorRetrofit {
    Retrofit retrofit;

    public AdaptadorRetrofit() {

    }
    public Retrofit getAdaptador(){
        //String URL = "https://atellar.com.ec/";
        //String URL = "http://localhost/apiretrofit/";
        String URL = "https://puce.estudioika.com/api/";
        retrofit = new Retrofit.Builder()
                .baseUrl(URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        return  retrofit;
    }
}
