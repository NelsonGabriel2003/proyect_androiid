package com.puce.retrofit;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AdaptadorProductos extends RecyclerView.Adapter<AdaptadorProductos.UsuarioViewHolder> implements View.OnClickListener{

    Context context;
    List<Producto> listaProductos;

    public AdaptadorProductos(Context context, List<Producto> listaProductos) {
        this.context = context;
        this.listaProductos = listaProductos;
    }

    @NonNull
    @Override
    public UsuarioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_rv_usuario, null, false);

        return new AdaptadorProductos.UsuarioViewHolder(vista);

    }



    @Override
    public void onBindViewHolder(@NonNull UsuarioViewHolder holder, int position) {
        holder.tvIdUsuario.setText(listaProductos.get(position).getIdProducto());
        holder.tvNombre.setText(listaProductos.get(position).getNombre());
        holder.tvDescripcion.setText(listaProductos.get(position).getDescripcion());
//        holder.btn.setOnClickListener(this);
        holder.setOnClickListeners();
    }

    @Override
    public int getItemCount() {
        return listaProductos.size();
    }

    @Override
    public void onClick(View view) {

    }

    public class UsuarioViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        Context context;
        TextView tvIdUsuario, tvNombre, tvDescripcion, tvPrecio;
        Button btn;
        public UsuarioViewHolder(@NonNull View itemView) {
            super(itemView);
            context     = itemView.getContext();
            tvIdUsuario = itemView.findViewById(R.id.tvIdUsuario);
            tvNombre    = itemView.findViewById(R.id.tvNombre);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
            tvPrecio    = itemView.findViewById(R.id.tvPrecio);
            //btn = itemView.findViewById(R.id.boton);


        }
        void setOnClickListeners(){
            //btn.setOnClickListener(this);
        }


    }
}
