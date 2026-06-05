package patos.tipos;

import patos.Pato;

public class PatoDeHule extends Pato {
    public PatoDeHule() {
        this.establecerComportamientoDeVuelo("sinVuelo");
        this.establecerComportamientoDeGraznido("chillido");
        this.dibujar();
    }

    @Override
    public void dibujar() {
        System.out.println("Soy un Pato de Hule.");
    }
}
