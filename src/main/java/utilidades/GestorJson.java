package utilidades;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import model.Producto;


import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import java.util.ArrayList;

public class GestorJson {

    public ArrayList<Producto> lectorJson(){
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://dummyjson.com/products?limit=0"))
                .GET()
                .build();
        ArrayList<Producto> productos = new ArrayList<>();
        try {
            Gson gson = new Gson();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                throw new RuntimeException("Error HTTP: " + response.statusCode());
            }
            String responseJson = response.body();
            JsonObject jsonObject = JsonParser.parseString(responseJson).getAsJsonObject();
            JsonArray jsonArray = jsonObject.getAsJsonArray("products");
            for (int i = 0; i < jsonArray.size(); i++) {
                Producto producto = gson.fromJson(jsonArray.get(i).toString(), Producto.class);
                productos.add(producto);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
        //System.out.println("Productos recibidos: " + productos.size());
        return productos;
    }
}
