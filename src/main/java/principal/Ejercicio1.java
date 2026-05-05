package principal;

import reader.JsonReader;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Ejercicio1 {
    public static void main(String[] args) {
        final var user = JsonReader.leerUsuarioJson();

        System.out.printf("name: %s%n", user.getName());
        System.out.printf("lat: %.2f, lng: %.2f%n", user.getAddress().getGeo().getLng(),user.getAddress().getGeo().getLat());
        System.out.printf("catchphrase: %s%n", user.getCompany().getCatchPhrase());
    }
}