package patos.tipos;

import patos.Pato;

public class PatoMallard extends Pato {
    public PatoMallard() {
        this.establecerComportamientoDeVuelo("volarConAlas");
        this.establecerComportamientoDeGraznido("quack");
        this.dibujar();
    }

    @Override
    public void dibujar() {
        System.out.println("Soy un Pato Mallard real.");
    }
}
