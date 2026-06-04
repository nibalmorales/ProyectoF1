package automovilismo;

import java.util.ArrayList;

public class Escuderia {

    private String nombre;
    private String director;

    private ArrayList<Piloto> pilotos = new ArrayList<>();

    public Escuderia(String nombre, String director, ArrayList<Piloto> pilotos) {
        this.nombre = nombre;
        this.director = director;
        this.pilotos = pilotos;
    }

    public void agregarPiloto(Piloto piloto){
        pilotos.add(piloto);
    }

    public Piloto buscarPilotoPorNombre(String nombre){
        if (!pilotos.isEmpty()){
            for (Piloto piloto : pilotos) {
                if (piloto.getNombre().equals(nombre))
                    return piloto;
            }
        }
        return null;
    }

    public boolean eliminarPilotoPorNombre(String nombre){
        Piloto piloto = this.buscarPilotoPorNombre(nombre);
        if(piloto!=null){
            pilotos.remove(piloto);
            return true;
        }
        return false;
    }


    @Override
    public String toString() {
        return "Escuderia{" +
                "nombre='" + nombre + '\'' +
                ", director='" + director + '\'' +
                ", pilotos=" + pilotos +
                '}';
    }
}
