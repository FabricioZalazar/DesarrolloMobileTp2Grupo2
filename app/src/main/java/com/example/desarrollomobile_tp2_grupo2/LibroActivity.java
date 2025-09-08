package com.example.desarrollomobile_tp2_grupo2;

import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.desarrollomobile_tp2_grupo2.databinding.ActivityLibroBinding;
import com.example.desarrollomobile_tp2_grupo2.databinding.ActivityMainBinding;

import ViewModel.LibroViewModel;

public class LibroActivity extends AppCompatActivity {

    private ActivityLibroBinding binding;

    private LibroViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        binding= ActivityLibroBinding.inflate(getLayoutInflater());

        viewModel = new ViewModelProvider(this).get(LibroViewModel.class);

        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });




        viewModel.getMutableLibro().observe(this, libro->{

            binding.tvTituloLibro.setText(libro.getTitulo());
            binding.tvAutorLibro.setText(libro.getAutor());
            binding.tvAOLibro.setText(String.valueOf(libro.getAño()));
            binding.tvCantPaginasLibro.setText(String.valueOf(libro.getCantPaginas()));
            binding.ivPortada.setImageResource(libro.getPortada());
            binding.tvGenero.setText(libro.getGeneros().get(0));
            binding.tvGenero2.setText(libro.getGeneros().get(1));
            binding.tvTexto.setText(libro.getTexto());

        });

        viewModel.cargarDatos(getIntent());

        binding.btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewModel.volver();
            }
        });



    }



}