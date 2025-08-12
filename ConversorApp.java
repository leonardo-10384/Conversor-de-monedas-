import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.Scanner;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ConversorApp {

    private static final String API_KEY = "e09d801ece763d55236e826f";
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/USD";
    private static Map<String, Double> rates;

    public static void main(String[] args) {
        if (!fetchRates()) {
            System.out.println("Error al obtener tasas de cambio. Saliendo.");
            return;
        }

        Scanner sc = new Scanner(System.in);
        int opcion;
        double cantidad, resultado;

        do {
            System.out.println("******************************************");
            System.out.println("Sea bienvenido/a al Conversor de Moneda =]");
            System.out.println("1) Dólar => Peso argentino");
            System.out.println("2) Peso argentino => Dólar");
            System.out.println("3) Dólar => Real brasileño");
            System.out.println("4) Real brasileño => Dólar");
            System.out.println("5) Dólar => Peso colombiano");
            System.out.println("6) Peso colombiano => Dólar");
            System.out.println("7) Salir");
            System.out.print("Elija una opción válida: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese cantidad en USD: ");
                    cantidad = sc.nextDouble();
                    resultado = cantidad * rates.get("ARS");
                    System.out.println("Equivalente en pesos argentinos: " + resultado);
                    break;
                case 2:
                    System.out.print("Ingrese cantidad en ARS: ");
                    cantidad = sc.nextDouble();
                    resultado = cantidad / rates.get("ARS");
                    System.out.println("Equivalente en dólares: " + resultado);
                    break;
                case 3:
                    System.out.print("Ingrese cantidad en USD: ");
                    cantidad = sc.nextDouble();
                    resultado = cantidad * rates.get("BRL");
                    System.out.println("Equivalente en reales brasileños: " + resultado);
                    break;
                case 4:
                    System.out.print("Ingrese cantidad en BRL: ");
                    cantidad = sc.nextDouble();
                    resultado = cantidad / rates.get("BRL");
                    System.out.println("Equivalente en dólares: " + resultado);
                    break;
                case 5:
                    System.out.print("Ingrese cantidad en USD: ");
                    cantidad = sc.nextDouble();
                    resultado = cantidad * rates.get("COP");
                    System.out.println("Equivalente en pesos colombianos: " + resultado);
                    break;
                case 6:
                    System.out.print("Ingrese cantidad en COP: ");
                    cantidad = sc.nextDouble();
                    resultado = cantidad / rates.get("COP");
                    System.out.println("Equivalente en dólares: " + resultado);
                    break;
                case 7:
                    System.out.println("¡Gracias por usar el conversor!");
                    break;
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }
            System.out.println();
        } while (opcion != 7);
        sc.close();
    }

    private static boolean fetchRates() {
        try {
            URL url = new URL(BASE_URL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            if (conn.getResponseCode() != HttpURLConnection.HTTP_OK) return false;

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder resp = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) resp.append(line);
            in.close();

            JsonObject json = JsonParser.parseString(resp.toString()).getAsJsonObject();
            rates = new Gson().fromJson(json.getAsJsonObject("conversion_rates"), Map.class);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
