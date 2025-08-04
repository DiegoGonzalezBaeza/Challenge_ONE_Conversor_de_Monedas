package calculos;

import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConversoDeMoneda {
    private static final String API_KEY = "371d7c0128e0808628e3d55a";

    public static double obtenerTasaCambio(String monedaBase, String monedaDestino) throws IOException, InterruptedException {
        String url = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/" + monedaBase;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());

        // Parsear JSON
        Gson gson = new Gson();
        var respuesta = gson.fromJson(response.body(), RespuestaTasaCambio.class);

        if (respuesta.conversion_rates.containsKey(monedaDestino)) {
            return respuesta.conversion_rates.get(monedaDestino);
        } else {
            throw new RuntimeException("No se encontró la tasa de cambio para " + monedaDestino);
        }
    }

    // Clase interna auxiliar para deserializar el JSON
    private static class RespuestaTasaCambio {
        String base_code;
        java.util.Map<String, Double> conversion_rates;
    }
}

