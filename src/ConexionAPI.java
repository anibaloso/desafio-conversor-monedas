import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConexionAPI {
    public Conversion conexion(String moneda1, String moneda2) {

        String link = "https://v6.exchangerate-api.com/v6/a7511a0bc832d9e201c092f8/pair/" + moneda1 + "/" + moneda2 + "/";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(link))
                .build();
        HttpResponse<String> response = null;
        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());

            Gson gson = new Gson();
            Conversion respuesta = gson.fromJson(response.body(), Conversion.class);
            return respuesta;

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
