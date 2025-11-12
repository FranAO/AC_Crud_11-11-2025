package com.example.ac_crud;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RolAdapter extends RecyclerView.Adapter<RolAdapter.RolViewHolder> {

    private ArrayList<Rol> listaRoles;
    private OnRolListener listener;

    public interface OnRolListener {
        void onEditarClick(Rol rol);
        void onEliminarClick(Rol rol);
    }

    public RolAdapter(ArrayList<Rol> listaRoles, OnRolListener listener) {
        this.listaRoles = listaRoles;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RolViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_rol, parent, false);
        return new RolViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RolViewHolder holder, int position) {
        Rol rol = listaRoles.get(position);
        holder.tvNombre.setText(rol.getNombre());
        holder.tvDescripcion.setText(rol.getDescripcion());

        holder.btnEditar.setOnClickListener(v -> listener.onEditarClick(rol));
        holder.btnEliminar.setOnClickListener(v -> listener.onEliminarClick(rol));
    }

    @Override
    public int getItemCount() {
        return listaRoles.size();
    }

    static class RolViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvDescripcion;
        ImageButton btnEditar, btnEliminar;

        public RolViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreRol);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcionRol);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}