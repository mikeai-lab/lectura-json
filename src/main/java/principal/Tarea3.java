package principal;

import reader.JsonReader;

public class Tarea3 {

    public static void main(String[] args) {
        final var arrayAttacks = JsonReader.leerArrayAttacks();
        for (var i = 0; i < arrayAttacks.length ; i++) {
            if(arrayAttacks[i].getAccuracy()>90){
                System.out.printf("El array es: %s%n", arrayAttacks[i]);
            }
        }
    }
}
