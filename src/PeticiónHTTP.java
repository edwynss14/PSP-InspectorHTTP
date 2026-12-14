import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.http.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Scanner;

public class PeticiónHTTP {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce una URL: ");
        String url = scanner.nextLine();
        HttpClient cliente = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(4))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();


        try {
            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofSeconds(4))
                    .GET()
                    .build();
            HttpResponse<String> respuesta = cliente.send(peticion,
                    HttpResponse.BodyHandlers.ofString());
            int r = respuesta.statusCode(); //declaré una variable tipo int, para saber el estado del código (es cierto que podía haber puesto solo respuesta.statusCode()
            // pero siento que de esta manera puedo utilizar de una manera más limpia el statusCode, en otros métodos, es decir, reutilizable)
            if(r == 200){
                Files.writeString(Path.of("pagina.html"), respuesta.body());
            }
            if(r >= 200 && r < 300){
                System.out.println("El código se ejecutó con éxito");

            }else if(r >= 300 && r < 400){
                System.out.println("Redirección: " + r);
            } else if (r >= 400 && r < 500) {
                System.out.println("Error del cliente: " + r);
                
            } else if (r >= 500 && r < 600) {
                System.out.println("Error del servidor: " + r);
            }
            System.out.println("Código: " + respuesta.statusCode());
            System.out.println("Carácteres: " + respuesta.body().length());

        }catch (HttpTimeoutException e){
            System.err.println("El servidor tarda más de lo esperado");
        }catch (IOException e){
            System.err.println("ERROR: " + e.getMessage());
        } catch (InterruptedException e){
            System.err.println("Petición interrumpida");
        }catch (IllegalArgumentException e){
            System.err.println("URL mal escrita. Recuerda añadir el prefijo http:// o https://");
        }
    }
}
