package ViewModel;

import android.app.Application;
import android.content.Intent;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.desarrollomobile_tp2_grupo2.LibroActivity;
import com.example.desarrollomobile_tp2_grupo2.MainActivity;

import Model.Libro;

public class LibroViewModel extends AndroidViewModel {

    private MutableLiveData<Libro> mutableLibro;
    public LibroViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Libro> getMutableLibro() {
        if (mutableLibro == null){
            mutableLibro = new MutableLiveData<>();
        }
        return mutableLibro;
    }

    public void cargarDatos(Intent intent){
        Libro libro = intent.getSerializableExtra("libro", Libro.class);

        if (libro!= null){
            mutableLibro.setValue(libro);
        }
    }

    public void volver(){
        Intent intent = new Intent(getApplication(), MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        getApplication().startActivity(intent);
    }
}
