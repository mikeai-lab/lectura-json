package principal;

import reader.JsonReader;

public class Tarea4 {
    public static void main(String[] args) {
        final var arrayPlanetas = JsonReader.leerArrayPlanetas();
        double sumapopulations = 0;
        for (var i = 0; i < arrayPlanetas.length ; i++) {
            if(arrayPlanetas[i].getName().equals("Hoth") || arrayPlanetas[i].getName().equals("Coruscant")){
                System.out.printf("El array es: %s%n", arrayPlanetas[i]);
                sumapopulations += arrayPlanetas[i].getPopulation();
            }
        }
        System.out.printf("La suma de population final es: %.2f%n", sumapopulations);
    }

}
