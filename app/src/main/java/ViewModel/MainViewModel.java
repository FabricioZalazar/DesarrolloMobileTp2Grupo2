package ViewModel;

import android.app.Application;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.example.desarrollomobile_tp2_grupo2.LibroActivity;
import com.example.desarrollomobile_tp2_grupo2.R;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import Model.Libro;

public class MainViewModel extends AndroidViewModel {

    List<String> lista = Arrays.asList("Fantasia", "Aventura");
    List<Libro> listaLibros =Arrays.asList(new Libro("El Hobbit","Jose", 1937,300, lista , R.drawable.portada ,"El Hobbit, o ida y vuelta es una novela de fantasía para niños del autor inglés J. R. R. Tolkien. Fue publicado en 1937 con gran éxito de crítica, siendo nominado a la Medalla Carnegie y galardonado con un premio del New York Herald Tribune a la mejor ficción juvenil."));
    public MainViewModel(@NonNull Application application) {
        super(application);
    }

    public void buscarLibro(String nombreLibro){
        for (Libro libro: listaLibros) {
            if(libro.getTitulo().toLowerCase().equals(nombreLibro.toLowerCase())){
                Intent intent = new Intent(getApplication(), LibroActivity.class);
                intent.putExtra("libro",libro);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                getApplication().startActivity(intent);

            }else{
                Toast.makeText(getApplication(), "Busca 'El Hobbit'", Toast.LENGTH_SHORT).show();
            }
        }


    }
}
