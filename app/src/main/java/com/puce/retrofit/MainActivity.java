package com.puce.retrofit;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class MainActivity extends AppCompatActivity {

    ImageButton btnIdBuscar;
    Button      btnEliminar,
                btnTodosBuscar,
                btnAgregar,
                btnEditar;
    EditText    etIdBuscar,
                etNombre,
                etDescripcion,
                etPrecio;

    RecyclerView    rvUsuarios;
    List<Producto>   listaProductos = new ArrayList<>();
    AdaptadorProductos adaptadorProductos;
    Retrofit retrofit;
    APIRest api;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        etIdBuscar      = findViewById(R.id.etIdBuscar);
        etNombre        = findViewById(R.id.etNombre);
        etDescripcion   = findViewById(R.id.etDescripcion);
        etPrecio        = findViewById(R.id.etPrecio);

        btnIdBuscar     = findViewById(R.id.btnIdBuscar);
        btnEliminar     = findViewById(R.id.btnEliminar);
        btnTodosBuscar  = findViewById(R.id.btnTodosBuscar);
        btnAgregar      = findViewById(R.id.btnAgregar);
        btnEditar       = findViewById(R.id.btnEditar);
        rvUsuarios      = findViewById(R.id.rvUsuarios);
        rvUsuarios.setLayoutManager(new GridLayoutManager(this, 1));
        retrofit = new AdaptadorRetrofit().getAdaptador();
        api      = retrofit.create(APIRest.class);
        getProductos(api);

        btnIdBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (etIdBuscar.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Ingrese ID a Buscar", Toast.LENGTH_LONG).show();
                } else {
                    getProducto(api, etIdBuscar.getText().toString());
                }
            }
        });

        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (etIdBuscar.getText().toString().equals("")) {
                    Toast.makeText(MainActivity.this, "Ingrese ID a Eliminar", Toast.LENGTH_LONG).show();
                } else {
                    eliminarUsuario(api, etIdBuscar.getText().toString());
                }
            }
        });

        btnTodosBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getProductos(api);
            }
        });

        btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if ((etNombre.getText().toString().equals("")) || (etDescripcion.getText().toString().equals("")) || (etPrecio.getText().toString().equals(""))) {
                    Toast.makeText(MainActivity.this, "Complete la información", Toast.LENGTH_LONG).show();
                } else {
                    double precio = Double.parseDouble(String.valueOf(etPrecio.getText()));
                    agregarProducto(api, etNombre.getText().toString(), etDescripcion.getText().toString(), precio);
                }
            }
        });

        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if ((etIdBuscar.getText().toString().equals("")) || (etNombre.getText().toString().equals("")) || (etDescripcion.getText().toString().equals(""))|| (etPrecio.getText().toString().equals(""))) {
                    Toast.makeText(MainActivity.this, "Complete la información", Toast.LENGTH_LONG).show();
                } else {
                    double precio = Double.parseDouble(String.valueOf(etPrecio.getText()));

                    editarProducto(api, etIdBuscar.getText().toString(), etNombre.getText().toString(), etDescripcion.getText().toString(), precio);
                }
            }
        });

    }

    public void getProducto(final APIRest api, String idProducto) {
        Log.d("TAG", "ENTRA METODO");
        listaProductos.clear();

        // ¡IMPORTANTE! Cambia Call<Usuario> a Call<List<Usuario>>
        Call<List<Producto>> call = api.obtenerProducto(idProducto);
        Log.d("TAG", "Headers " + call);

        // ¡IMPORTANTE! Cambia Callback<Usuario> a Callback<List<Usuario>>
        call.enqueue(new Callback<List<Producto>>() {
            @Override
            public void onResponse(Call<List<Producto>> call, Response<List<Producto>> response) {
                Log.d("TAG", "Error Body " + response.errorBody());
                Log.d("TAG", "Mensaje " + response.message());
                Log.d("TAG", "RAW " + response.raw());
                Log.d("TAG", "Headers " + response.headers());

                switch (response.code()) {
                    case 200:
                        // Ahora response.body() te dará una lista de usuarios
                        List<Producto> productosEncontrados = response.body();

                        // Verifica que la lista no sea nula y contenga elementos
                        if (productosEncontrados != null && !productosEncontrados.isEmpty()) {
                            // Si la lista tiene elementos, toma el primer (y único) usuario
                            Producto productoUnico = productosEncontrados.get(0);

                            // Limpia la lista actual y añade el usuario encontrado
                            listaProductos.clear(); // Ya lo haces al inicio, pero es buena práctica
                            listaProductos.add(productoUnico); // Añade el usuario individual

                            etIdBuscar.setText("");
                            adaptadorProductos = new AdaptadorProductos(MainActivity.this, listaProductos);
                            rvUsuarios.setAdapter(adaptadorProductos);
                        } else {
                            // Esto ocurre si la API devuelve un 200 OK pero con un array vacío []
                            Toast.makeText(MainActivity.this, "Usuario no encontrado (respuesta vacía)", Toast.LENGTH_SHORT).show();
                            etIdBuscar.setText("");
                            getProductos(api); // O el manejo que desees si no se encuentra
                        }
                        break;
                    case 204: // No Content: la petición fue exitosa pero no hay datos que devolver
                        Toast.makeText(MainActivity.this, "No existe ese registro", Toast.LENGTH_SHORT).show();
                        etIdBuscar.setText("");
                        getProductos(api);
                        break;
                    default: // Para cualquier otro código de respuesta HTTP
                        Toast.makeText(MainActivity.this, "Error: " + response.message() + " (Código: " + response.code() + ")", Toast.LENGTH_SHORT).show();
                        break;
                }
            }

            @Override
            public void onFailure(Call<List<Producto>> call, Throwable throwable) {
                System.out.println("Error " + throwable);
                Toast.makeText(MainActivity.this, "Error de conexión: " + throwable.getMessage(), Toast.LENGTH_LONG).show();
            }

        });
    }

    public void getProductos(APIRest api) {
        listaProductos.clear();
        Call<List<Producto>> call = api.obtenerProductos();

        call.enqueue(new Callback<List<Producto>>() {
            @Override
            public void onResponse(Call<List<Producto>> call, Response<List<Producto>> response) {
                Log.d("TAG", "Error Body "+response.errorBody());
                Log.d("TAG", "Mensaje "+response.message());
                Log.d("TAG", "RAW "+response.raw());
                Log.d("TAG", "Headers "+response.headers());
                listaProductos = new ArrayList<Producto>(response.body());
                adaptadorProductos = new AdaptadorProductos(MainActivity.this, listaProductos);
                rvUsuarios.setAdapter(adaptadorProductos);
            }

            @Override
            public void onFailure(Call<List<Producto>> call, Throwable throwable) {
                Log.e("TAG","Error "+throwable);
            }


        });
    }

    public void eliminarUsuario(final APIRest api, String idProducto) {
        listaProductos.clear();
        Call<Void> call = api.eliminarProducto(idProducto);
        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                switch (response.code()) {
                    case 200:
                        Toast.makeText(MainActivity.this, "Se elimino correctamente", Toast.LENGTH_SHORT);
                        etIdBuscar.setText("");
                        getProductos(api);
                        break;
                    case 204:
                        Toast.makeText(MainActivity.this, "No se elimino el registro", Toast.LENGTH_SHORT).show();
                        etIdBuscar.setText("");
                        break;
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {

            }
        });
    }

    public void agregarProducto(final APIRest api, String nombre, String descripcion, Double precio) {
        listaProductos.clear();
        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setPrecio(precio);

        Call<Void> call = api.agregarProducto(producto);
        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.d("TAG", "Codigo "+response.code());
                Log.d("TAG", "Body "+response.body());
                Log.d("TAG", "Error Body "+response.errorBody());
                Log.d("TAG", "Mensaje "+response.message());
                Log.d("TAG", "RAW "+response.raw());
                Log.d("TAG", "Headers "+response.headers());

                switch (response.code()) {

                    case 400:
                        Toast.makeText(MainActivity.this, "Faltaron campos.", Toast.LENGTH_SHORT);
                        etNombre.setText("");
                        etDescripcion.setText("");
                        etPrecio.setText("");
                        break;
                    case 200:
                        Toast.makeText(MainActivity.this, "Se inserto correctamente", Toast.LENGTH_SHORT);
                        etNombre.setText("");
                        etDescripcion.setText("");
                        etPrecio.setText("");
                        getProductos(api);
                        break;
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                System.out.println("Error agregar "+t);
            }
        });
    }

    public void editarProducto(final APIRest api, String idUsuario, String nombre, String descripcion, Double precio) {
        listaProductos.clear();
        Producto producto = new Producto();
        producto.setIdUsuario(idUsuario);
        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setPrecio(precio);

        Call<Void> call = api.editarProducto(producto);
        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                switch (response.code()) {
                    case 400:
                        Toast.makeText(MainActivity.this, "No se puede editar.", Toast.LENGTH_SHORT).show();
                        etIdBuscar.setText("");
                        etNombre.setText("");
                        etDescripcion.setText("");
                        etPrecio.setText("");
                        break;
                    case 200:
                        Toast.makeText(MainActivity.this, "Se edito correctamente", Toast.LENGTH_SHORT).show();
                        etIdBuscar.setText("");
                        etNombre.setText("");
                        etDescripcion.setText("");
                        etPrecio.setText("");
                        getProductos(api);
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {

            }
        });
    }
}