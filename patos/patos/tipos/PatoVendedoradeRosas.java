package patos.tipos;

import patos.Pato;

public class PatoVendedoradeRosas extends Pato {

    public PatoVendedoradeRosas(){
        this.establecerComportamientoDeGraznido("ñero");
        this.establecerComportamientoDeVuelo("volarConAlas");
        this.dibujar();
    }

    @Override
    public void dibujar() {
       System.out.println("dibujo con un pato con el cigarro");
        
    }
    


    
}
