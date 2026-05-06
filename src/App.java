import Controllers.SortMethods;
import java.util.concurrent.Callable;
import models.Results;

public class App {
    public static void main(String[] args) throws Exception {
        int size = 100000;
        int [] arreglo = generate(size);
        int [] arreglo2 = arreglo.clone();
        int [] arreglo3 = arreglo.clone();

        SortMethods metodos = new SortMethods();

        Callable <Void> funcionBubble = ()->{
            metodos.sortBubble(arreglo2);

            return null;
        };
        Results rBuble = BenchMarking.medirTiempo(funcionBubble, "Burbuja", size);
        System.out.println(rBuble.getName() + "=" + rBuble.getTime());

        Callable <Void> funcionBubbleAvz = ()->{
            metodos.sortBubbleAvan(arreglo2);

            return null;
        };
        Results ruBuble = BenchMarking.medirTiempo(funcionBubbleAvz, "Burbuja Avz", size);
        System.out.println(ruBuble.getName() + "=" + ruBuble.getTime());

        Callable <Void> funcionBubbleshell = ()->{
            metodos.sortBubbleshell(arreglo3);
            return null;
        };
        Results ruBuble1 = BenchMarking.medirTiempo(funcionBubbleshell, "Burbuja Shell", size);
        System.out.println(ruBuble1.getName() + "=" + ruBuble1.getTime());
    }
    public static int [] generate(int size){
        int [] array = new int[size];
        for(int i =0; i < size ; i++){
            int numero = (int)( Math.random()*10000);
            array[i] = numero;
        }
        return array;
    }
}
