package patos.tipos;

import patos.Pato;

public class PatoMandarin extends Pato {
    public PatoMandarin() {
        this.establecerComportamientoDeVuelo("volarConAlas");
        this.establecerComportamientoDeGraznido("quack");
        this.dibujar();
    }

    @Override
    public void dibujar() {
        System.out.println("Soy un Pato Mandarin.");
    }
}
