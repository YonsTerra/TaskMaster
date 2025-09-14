package com.diegodev.taskmaster;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RatingBar ratingBar;
    private Spinner spinnerEstado;
    private RadioGroup rgCategoria;
    private CheckBox cbCompletada;
    private ProgressBar progressBar;
    private Button btnGuardar;
    private RecyclerView rvTareas;

    private ArrayList<String> listaTareas = new ArrayList<>();
    private TareaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        //  VINCULAR VISTAS
        ratingBar     = findViewById(R.id.ratingBar);
        spinnerEstado = findViewById(R.id.spinnerEstado);
        rgCategoria   = findViewById(R.id.rgCategoria);
        cbCompletada  = findViewById(R.id.cbCompletada);
        progressBar   = findViewById(R.id.progressBar);
        btnGuardar    = findViewById(R.id.btnGuardar);
        rvTareas      = findViewById(R.id.rvTareas);

        // SPINNER para los estados
        String[] estados = {"Pendiente","En progreso","Finalizada"};
        ArrayAdapter<String> spAdapter =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, estados);
        spAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEstado.setAdapter(spAdapter);

        // RECYCLER VIEW
        rvTareas.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TareaAdapter(listaTareas);
        rvTareas.setAdapter(adapter);

        // CHECKBOX  actualiza progreso
        cbCompletada.setOnCheckedChangeListener((buttonView, isChecked) -> {
            progressBar.setProgress(isChecked ? 100 : 0);
        });

        // OTÓN GUARDAR
        btnGuardar.setOnClickListener(v -> {
            // Obtener datos seleccionados
            float prioridad = ratingBar.getRating();
            String estado = spinnerEstado.getSelectedItem().toString();

            int selectedId = rgCategoria.getCheckedRadioButtonId();
            String categoria = "";
            if (selectedId != -1) {
                RadioButton rb = findViewById(selectedId);
                categoria = rb.getText().toString();
            }

            // Crear texto de tarea y añadir a la lista
            String tarea = "Prioridad: " + prioridad +
                    " | Estado: " + estado +
                    " | Categoria: " + categoria;
            listaTareas.add(tarea);
            adapter.notifyItemInserted(listaTareas.size()-1);

            Toast.makeText(this, "Tarea guardada", Toast.LENGTH_SHORT).show();
        });
    }
}
