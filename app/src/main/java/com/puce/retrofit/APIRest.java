package com.puce.retrofit;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Query;

public interface APIRest {
    @GET("api-android.php")
    Call<List<Producto>> obtenerProductos();

    @GET("api-android.php")
    Call<List<Producto>> obtenerProducto(
            @Query("record") String record
    );

    @POST("api-android.php")
    Call<Void> agregarProducto(
            @Body Producto producto
    );

    @PUT("api-android.php")
    Call<Void> editarProducto(
            @Body Producto producto
    );

    @DELETE("api-android.php")
    Call<Void> eliminarProducto(
            @Query("record") String record
    );
}
