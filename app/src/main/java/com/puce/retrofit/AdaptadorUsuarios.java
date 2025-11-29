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

public class AdaptadorUsuarios extends RecyclerView.Adapter<AdaptadorUsuarios.UsuarioViewHolder> implements View.OnClickListener{

    Context context;
    List<Usuario> listaUsuarios;

    public AdaptadorUsuarios(Context context, List<Usuario> listaUsuarios) {
        this.context = context;
        this.listaUsuarios = listaUsuarios;
    }

    @NonNull
    @Override
    public UsuarioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_rv_usuario, null, false);

        return new AdaptadorUsuarios.UsuarioViewHolder(vista);

    }



    @Override
    public void onBindViewHolder(@NonNull UsuarioViewHolder holder, int position) {
        holder.tvIdUsuario.setText(listaUsuarios.get(position).getIdUsuario());
        holder.tvNombre.setText(listaUsuarios.get(position).getNombre());
        holder.tvTelefono.setText(listaUsuarios.get(position).getTelefono());
//        holder.btn.setOnClickListener(this);
        holder.setOnClickListeners();
    }

    @Override
    public int getItemCount() {
        return listaUsuarios.size();
    }

    @Override
    public void onClick(View view) {

    }

    public class UsuarioViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        Context context;
        TextView tvIdUsuario, tvNombre, tvTelefono;
        Button btn;
        public UsuarioViewHolder(@NonNull View itemView) {
            super(itemView);
            context = itemView.getContext();
            tvIdUsuario = itemView.findViewById(R.id.tvIdUsuario);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvTelefono = itemView.findViewById(R.id.tvDescripcion);
            //btn = itemView.findViewById(R.id.boton);


        }
        void setOnClickListeners(){
            //btn.setOnClickListener(this);
        }


    }
}
