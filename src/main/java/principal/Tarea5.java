package principal;

import modelos.Planetas;
import reader.JsonReader;

import java.util.Arrays;

public class Tarea5 {
    public static void main(String[] args) {
        final var arrayPlanetas = JsonReader.leerArrayPlanetas();
        ordenarArray(arrayPlanetas);
        System.out.printf("El array ordenado es: %s%n", Arrays.toString(arrayPlanetas));

    }

    private static void ordenarArray(Planetas[] array){
        final var n = array.length;

        for (var i = 0; i < n; i++) {
            for (var j = 0; j < n-i-1; j++) {
                if(array[j].toString().compareTo(array[j+1].toString())>=0){
                    final var temp = array[j+1];
                    array[j+1] = array[j];
                    array[j] = temp;
                }
            }

        }
    }



}
