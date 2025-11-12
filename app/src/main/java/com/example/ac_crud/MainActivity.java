package com.example.ac_crud;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements RolAdapter.OnRolListener {

    EditText edtNombreRol, edtDescripcionRol;
    Button btnGuardarRol;
    RecyclerView rvRoles;
    DBHelper db;
    RolAdapter adapter;
    ArrayList<Rol> listaRoles;
    Rol rolEditando = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNombreRol = findViewById(R.id.edtNombreRol);
        edtDescripcionRol = findViewById(R.id.edtDescripcionRol);
        btnGuardarRol = findViewById(R.id.btnGuardarRol);
        rvRoles = findViewById(R.id.rvRoles);

        db = new DBHelper(this);

        rvRoles.setLayoutManager(new LinearLayoutManager(this));
        cargarRoles();

        btnGuardarRol.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = edtNombreRol.getText().toString().trim();
                String descripcion = edtDescripcionRol.getText().toString().trim();

                if (nombre.isEmpty()){
                    Toast.makeText(MainActivity.this, "El nombre es obligatorio", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean exito;
                if (rolEditando == null) {
                    Rol nuevoRol = new Rol(0, nombre, descripcion);
                    exito = db.insertarRol(nuevoRol);
                } else {
                    rolEditando.setNombre(nombre);
                    rolEditando.setDescripcion(descripcion);
                    exito = db.editarRol(rolEditando);
                    rolEditando = null;
                    btnGuardarRol.setText("Guardar Rol");
                }

                if (exito){
                    Toast.makeText(MainActivity.this, "Rol guardado", Toast.LENGTH_SHORT).show();
                    limpiarCampos();
                    cargarRoles();
                } else {
                    Toast.makeText(MainActivity.this, "Error al guardar", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void cargarRoles() {
        listaRoles = db.obtenerRoles();
        adapter = new RolAdapter(listaRoles, this);
        rvRoles.setAdapter(adapter);
    }

    private void limpiarCampos() {
        edtNombreRol.setText("");
        edtDescripcionRol.setText("");
        rolEditando = null;
        btnGuardarRol.setText("Guardar Rol");
    }

    @Override
    public void onEditarClick(Rol rol) {
        rolEditando = rol;
        edtNombreRol.setText(rol.getNombre());
        edtDescripcionRol.setText(rol.getDescripcion());
        btnGuardarRol.setText("Actualizar Rol");
    }

    @Override
    public void onEliminarClick(Rol rol) {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar Rol")
                .setMessage("¿Está seguro de eliminar este rol?")
                .setPositiveButton("Sí", (dialog, which) -> {
                    boolean exito = db.eliminarRol(rol.getId());
                    if (exito) {
                        Toast.makeText(this, "Rol eliminado", Toast.LENGTH_SHORT).show();
                        cargarRoles();
                        if (rolEditando != null && rolEditando.getId() == rol.getId()) {
                            limpiarCampos();
                        }
                    } else {
                        Toast.makeText(this, "Error al eliminar", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }
}