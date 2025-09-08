package Model;

import java.io.Serializable;
import java.util.List;

public class Libro implements Serializable {

    private String titulo;

    private String autor;
    private int año;
    private int cantPaginas;
    private List<String> generos;
    private int portada;
    private  String texto;

    public Libro(String titulo,String autor, int año, int cantPaginas, List<String> generos, int portada, String texto) {
        this.titulo = titulo;
        this.autor = autor;
        this.año = año;
        this.cantPaginas = cantPaginas;
        this.generos = generos;
        this.portada = portada;
        this.texto = texto;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public int getCantPaginas() {
        return cantPaginas;
    }

    public void setCantPaginas(int cantPaginas) {
        this.cantPaginas = cantPaginas;
    }

    public List<String> getGeneros() {
        return generos;
    }

    public void setGeneros(List<String> generos) {
        this.generos = generos;
    }

    public int getPortada() {
        return portada;
    }

    public void setPortada(int portada) {
        this.portada = portada;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }
}
