package principal;

import modelos.Attacks;
import reader.JsonReader;

import java.util.Arrays;

public class Tarea2 {
    public static void main(String[] args) {
        final var arrayAttacks = JsonReader.leerArrayAttacks();
        ordenarArray(arrayAttacks);
        System.out.printf("El array ordenado es: %s%n", Arrays.toString(arrayAttacks));
    }

    private static void ordenarArray(Attacks[] array){
        final var n = array.length;

        for (var i = 0; i < n; i++) {
            for (var j = 0; j < n-i-1; j++) {
                if(array[j].getPower()>array[j+1].getPower()){
                    final var temp = array[j+1];
                    array[j+1] = array[j];
                    array[j] = temp;
                }
            }

        }
    }


}
