package handlers;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import entities.Vaca;
import managers.VacaManager;
import repositories.VacaRepository;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class VacaHandler implements HttpHandler {

    protected VacaManager vacaManager = new VacaManager(new VacaRepository());

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();

        if (method.equals("GET")) {
            List<Vaca> vacas = this.vacaManager.listVacas();

            ObjectMapper objectMapper = new ObjectMapper();
            String json = objectMapper.writeValueAsString(vacas); // JSON string

            byte[] response = json.getBytes(StandardCharsets.UTF_8); // Turns into bytes
            // Sets the response headers
            exchange.getResponseHeaders().set(
                    "Content-Type",
                    "application/json; charset=UTF-8"
            );
            exchange.sendResponseHeaders(200, response.length);

            // Catches the responseBody, and fills it with the bytes generated in response
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response);
            }
        }
        else if (method.equals("POST")) {
            InputStream body = exchange.getRequestBody();
            String json = new String(body.readAllBytes(), StandardCharsets.UTF_8);

            ObjectMapper objectMapper = new ObjectMapper();
            Vaca vaca = objectMapper.readValue(json, Vaca.class);
            this.vacaManager.registerVaca(vaca);
        }
    }
}
