package paquete1;


import static java.lang.System.out;
import java.util.Locale;
import java.util.Scanner;

public class Ejemplo043 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declarar y generar arreglos en Java
         Scanner entrada = new Scanner(System.in);
         entrada.useLocale(Locale.US);
        // arreglo de tipo entero
        // int[] arreglo1 = new int[5];
        int suma = 0;
        double promedio;
        int[] arreglo1 = {1000, 1, 2, 2000, 300};
        String acumulador = "";
        // System.out.println(arreglo1.length);
        // arreglo1[2] = 1000;
        int valor;
        for (int i = 0; i < arreglo1.length; i++) {
            System.out.println("Ingrese un valor por favor:");

            valor = entrada.nextInt();
            arreglo1[i] = valor;
            
            suma = suma + arreglo1[i];
            acumulador = String.format("%sSubindice o Indice %d, "
                    + "con valor %d\n",
                    acumulador, i, arreglo1[i]);
        }
        promedio = (double) suma / arreglo1.length;
        acumulador = String.format("%sLa suma total es: %d\n",
                acumulador, suma);
        acumulador = String.format("%sEl promedio es: %.2f\n",
                acumulador, promedio);
        System.out.printf("%s\n", acumulador);
        
      /*
        la palabra double indica que guarda numeros con decimales
        */
       

    }

}
