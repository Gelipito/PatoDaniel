package patos;

import comportamientos.graznido.*;
import comportamientos.vuelo.*;

import java.util.Map;
import java.util.HashMap;

public abstract class Pato {
    private Map<String, ComportamientoDeVuelo> comportamientoDeVuelo = new HashMap<>();
    private Map<String, ComportamientoDeGraznido> comportamientoDeGraznido = new HashMap<>();

    protected ComportamientoDeVuelo tipoVuelo;
    protected ComportamientoDeGraznido tipoGraznido;

    public Pato() {
        comportamientoDeVuelo.put("volarConAlas", new VolarConAlas());
        comportamientoDeVuelo.put("sinVuelo", new SinVuelo());

        comportamientoDeGraznido.put("quack", new Quack());
        comportamientoDeGraznido.put("chillido", new Chillido());
        comportamientoDeGraznido.put("mudo", new Mudo());
        comportamientoDeGraznido.put("ñero", new ñero());

    }

    public void nadar() {
        System.out.println("Todos los patos flotan, incluso los señuelos.");
    }

    /** Cada subclase decide como se dibuja a si misma. */
    public abstract void dibujar();

    public void hacerQuack() {
        this.tipoGraznido.quack();
    }

    public void emprenderVuelo() {
        this.tipoVuelo.volar();
    }

    protected void establecerComportamientoDeVuelo(String tipoVuelo) {
        if (comportamientoDeVuelo.containsKey(tipoVuelo)) {
            this.tipoVuelo = comportamientoDeVuelo.get(tipoVuelo);
        }
    }

    protected void establecerComportamientoDeGraznido(String tipoGraznido) {
        if (comportamientoDeGraznido.containsKey(tipoGraznido)) {
            this.tipoGraznido = comportamientoDeGraznido.get(tipoGraznido);
        }
    }
}
