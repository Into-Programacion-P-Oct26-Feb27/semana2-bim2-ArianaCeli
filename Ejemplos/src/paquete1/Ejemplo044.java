package paquete1;

import java.util.Locale;
import java.util.Scanner;

public class Ejemplo044 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declarar y generar arreglos en Java
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        int suma = 0;
        double promedio;
        int[] arreglo1 = new int[5];
        String acumulador = "";
        int valor;

        for (int i = 0; i < arreglo1.length; i++) {
            System.out.println("Ingrese un valor por favor (entre 18 y 60):");
            valor = entrada.nextInt();

            // Límite: mayor a 17 (desde 18) y hasta 60
            if (valor > 17 && valor <= 60) {
                arreglo1[i] = valor;
                suma = suma + arreglo1[i];
                acumulador = String.format("%sSubindice o Indice %d, "
                        + "con valor %d\n",
                        acumulador, i, arreglo1[i]);
            } else {
                System.out.println("Valor fuera de rango. Intente de nuevo.");
                i--; // Retrocede el índice para volver a pedir esta misma posición
            }
        }

        promedio = (double) suma / arreglo1.length;
        acumulador = String.format("%sLa suma total es: %d\n",
                acumulador, suma);
        acumulador = String.format("%sEl promedio es: %.2f\n",
                acumulador, promedio);
        System.out.printf("%s\n", acumulador);
    }
}

        
      /*
        la palabra double indica que guarda numeros con decimales
        */
       

    


