import automovilismo.Escuderia;
import automovilismo.Monoplaza;
import automovilismo.Piloto;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> patrocinadoresOficiales = new ArrayList<>();
        ArrayList<Piloto> pilotos = new ArrayList<>();
        patrocinadoresOficiales.add("Oracle");
        patrocinadoresOficiales.add("RedBULL");

        Monoplaza monoplaza = new Monoplaza("RB21","2026",1,true,patrocinadoresOficiales);
        Monoplaza monoplaza2 = new Monoplaza("RB22","2025",2,true,patrocinadoresOficiales);

        Piloto piloto = new Piloto("Max",34,25000,"Monaco",monoplaza);
        Piloto piloto2 = new Piloto("Checo",36,2000,"Mexico",monoplaza2);

        pilotos.add(piloto);
        Escuderia redBullRacing = new Escuderia("Redbull Raicin","Stall Halli",pilotos);
        redBullRacing.agregarPiloto(piloto2);
        redBullRacing.eliminarPilotoPorNombre("Max");
        System.out.println(redBullRacing.toString());

    }
}