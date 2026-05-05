package reader;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import modelos.Attacks;
import modelos.Joke;
import modelos.Planetas;
import modelos.User;
import modelos.Usuario;
import utilities.Logs;

import java.io.File;
import java.io.IOException;

public class JsonReader {
    private final static String userPath = "src/main/resources/data/user.json";
    private final static String jokesPath = "src/main/resources/data/jokes.json";
    private final static String UsuarioPath = "src/main/resources/data/usuario.json";
    private final static String AttacksPath = "src/main/resources/data/ataques.json";
    private final static String PlanetasPath = "src/main/resources/data/planetas.json";


    public static User leerUsuarioJson(){
        final var objectMapper = new ObjectMapper();

        try{
            return objectMapper.readValue(new File(userPath), User.class);
        }catch (IOException ioException){
            Logs.error("IOException: %s", ioException.getLocalizedMessage());
            throw new RuntimeException();
        }
    }
    public static Usuario leerUsuarioJson2(){
        final var objectMapper = new ObjectMapper();

        try{
            return objectMapper.readValue(new File(UsuarioPath), Usuario.class);
        }catch (IOException ioException){
            Logs.error("IOException: %s", ioException.getLocalizedMessage());
            throw new RuntimeException();
        }
    }

    public static Joke[] leerArrayJoke(){
        final var objectMapper = new ObjectMapper();
        try{
            return objectMapper.readValue(
                    new File(jokesPath), TypeFactory.defaultInstance().constructArrayType(Joke.class)
            );
        }catch(IOException ioException){
            Logs.error("IOException: %s", ioException.getLocalizedMessage());
            throw new RuntimeException();
        }
    }

    public static Attacks[] leerArrayAttacks(){
        final var objectMapper = new ObjectMapper();
        try{
            return objectMapper.readValue(
                    new File(AttacksPath), TypeFactory.defaultInstance().constructArrayType(Attacks.class)
            );
        }catch(IOException ioException){
            Logs.error("IOException: %s", ioException.getLocalizedMessage());
            throw new RuntimeException();
        }

    }

    public static Planetas[] leerArrayPlanetas() {
        final var objectMapper = new ObjectMapper();
        try {
            return objectMapper.readValue(
                    new File(PlanetasPath), TypeFactory.defaultInstance().constructArrayType(Planetas.class)
            );
        } catch (IOException ioException) {
            Logs.error("IOException: %s", ioException.getLocalizedMessage());
            throw new RuntimeException();
        }


    }
}
