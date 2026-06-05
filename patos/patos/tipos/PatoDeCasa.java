package patos.tipos;

import patos.Pato;

public class PatoDeCasa extends Pato {
    public PatoDeCasa() {
        this.establecerComportamientoDeVuelo("sinVuelo");
        this.establecerComportamientoDeGraznido("mudo");
        this.dibujar();
    }

    @Override
    public void dibujar() {
        System.out.println("Soy un Pato de Casa (señuelo).");
    }
}
