package principal;

import reader.JsonReader;

public class Tarea1 {
    public static void main(String[] args) {
        final var usuario = JsonReader.leerUsuarioJson2();
        final var valorMonetarioString = usuario.getBalance();
        final var valorMonetarioDouble = convertirMonedaDouble(valorMonetarioString);

        if(valorMonetarioDouble>3500 && usuario.getAge()<40) {
            System.out.printf("La persona %s tiene un crédito APROBADO", usuario.getName());
        }else{
            System.out.printf("La persona %s tiene un crédito DESAPROBADO", usuario.getName());
        }

    }

    public static double convertirMonedaDouble(String valorMonetario) {
        // Elimina todo lo que no sea número, punto o coma
        String numeroLimpio = valorMonetario.replaceAll("[^\\d.,]", "");

        // Reemplaza coma por punto si es necesario
        numeroLimpio = numeroLimpio.replace(",", ".");

        return Double.parseDouble(numeroLimpio);
    }
}
