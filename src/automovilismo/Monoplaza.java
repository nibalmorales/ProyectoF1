package automovilismo;

import java.util.ArrayList;

public class Monoplaza {

    private String nombre;
    private String temporada;
    private int numeroPiloto;
    private boolean DRS;
    ArrayList<String> patrocinadoresOficiales;


    public Monoplaza(String nombre, String temporada, int numeroPiloto, boolean DRS, ArrayList<String> patrocinadoresOficiales) {
        this.nombre = nombre;
        this.temporada = temporada;
        this.numeroPiloto = numeroPiloto;
        this.DRS = DRS;
        this.patrocinadoresOficiales = patrocinadoresOficiales;

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTemporada() {
        return temporada;
    }

    public void setTemporada(String temporada) {
        this.temporada = temporada;
    }

    public int getNumeroPiloto() {
        return numeroPiloto;
    }

    public void setNumeroPiloto(int numeroPiloto) {
        this.numeroPiloto = numeroPiloto;
    }

    public boolean isDRS() {
        return DRS;
    }

    public void setDRS(boolean DRS) {
        this.DRS = DRS;
    }

    public ArrayList<String> getPatrocinadoresOficiales() {
        return patrocinadoresOficiales;
    }

    public void setPatrocinadoresOficiales(ArrayList<String> patrocinadoresOficiales) {
        this.patrocinadoresOficiales = patrocinadoresOficiales;
    }

    public void agregarPatrocinador(String patrocinador){
        this.patrocinadoresOficiales.add(patrocinador);
    }


    @Override
    public String toString() {
        return "Monoplaza{" +
                "nombre='" + nombre + '\'' +
                ", temporada='" + temporada + '\'' +
                ", numeroPiloto=" + numeroPiloto +
                ", DRS=" + DRS +
                ", patrocinadoresOficiales=" + patrocinadoresOficiales +
                '}';
    }
}
