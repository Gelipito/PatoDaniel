import patos.Pato;
import patos.tipos.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("------------------------------------");
        Pato mallard = new PatoMallard();
        mallard.emprenderVuelo();
        mallard.hacerQuack();

        System.out.println("------------------------------------");
        Pato hule = new PatoDeHule();
        hule.emprenderVuelo();
        hule.hacerQuack();

        System.out.println("------------------------------------");
        Pato Mandarin = new PatoMandarin();
        Mandarin.emprenderVuelo();
        Mandarin.hacerQuack();

        System.out.println("------------------------------------");
        Pato patoDeCasa = new PatoDeCasa();
        patoDeCasa.emprenderVuelo();
        patoDeCasa.hacerQuack();
    }
}
