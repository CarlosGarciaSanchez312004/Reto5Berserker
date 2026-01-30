import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class Main {

    // Token de acceso a la API (Bearer Token)
    // RECUERDA: Este token caduca, si da error 401 hay que generar uno nuevo.
    private static final String TOKEN = "eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJhZ2UiOiIiLCJhcGlrZXkiOiI1ZjczODE2Yy02OGM1LTQ0ZGMtYmZkOS04Nzk1NmI5ZDgzNTQiLCJjb21tdW5pdHlfc3VwcG9ydGVkIjpmYWxzZSwiZXhwIjoxNzcyMzQ1NTA0LCJnZW5kZXIiOiIiLCJoaXRzX3Blcl9kYXkiOjEwMDAwMDAwMCwiaGl0c19wZXJfbW9udGgiOjEwMDAwMDAwMCwiaWQiOiIyOTMxMTAwIiwiaXNfbW9kIjpmYWxzZSwiaXNfc3lzdGVtX2tleSI6ZmFsc2UsImlzX3RydXN0ZWQiOmZhbHNlLCJwaW4iOiJzdHJpbmciLCJyb2xlcyI6W10sInRlbmFudCI6InR2ZGIiLCJ1dWlkIjoiIn0.qD4MvogM9Y90qwTnMRX0AlGK02XUUuJv2dfMeH0UnGY02MU2tbTF-DdgRchA9QC1FW_qSzX3BPQJNRS0jmhaA6ink9krE7UyMD7RfJ-XUxhAN324GQeew1RaXiIL7ME-YFy-k4JvLubZGtQiFk9QAZhbvJfHb3izoWe-sEAkaIiFU-q0KJylo0K-8dH_B8UOhl-RdUToSLc8Si3ugif2mF42nDrqL2a3R0Zz80KQmgXeSgLCvsc4uQaNJqxynK0YTBYo3nz5YbxGF5cPDimkBEW-oXoSS9JpK9lj-plFS-VHxL3_2bGYD_s5z2QJOyI0az4AMGfuXtZI8FyziJmRFluXQFte3K4XlcsSGelUgmwxhCNdjprMZzHkK8egZim4-w-rVBy9dwTfm4lV7vxDNEctRFWGeeY55QL-ZanRvmfxxA_igg2z8YtvZp8Wd1pciaFjS6kNF-IOZyyq-AQ4BGneenbxSJ8C5RjTlRM4F35-7-CtFEFWNIYvZsqMNy99gTA2hapPa-Xc1kfK5iLuy6XA8JgffSBh6Kw9vciKiR3SzKA4PXkVwfXEvjAdBNdbTLEZIDoOyXNPvs2RHC2ab63YVy-89v68KXKK70aPMxjdj4dyyiledcJRzXFxov3NfgN9Fh8dlpvTSYS-m3iJPCsg50KzOVa1y-Hq8QLCW-k";

    // URL base de la versión 4 de TheTVDB
    private static final String BASE_URL = "https://api4.thetvdb.com/v4";

    public static void main(String[] args) {
        System.out.println("INICIANDO RESOLUCIÓN RETO 5 - MODO BERSERKER");

        try {
            // -----------------------------------------------------------
            // PREGUNTA 1: Cantidad de series 'Dragon Ball' registradas
            // -----------------------------------------------------------
            System.out.println("\n--- 1. BUSQUEDA Y FILTRADO DE SERIES ---");

            // Codificamos la query para evitar errores con espacios
            String q1 = URLEncoder.encode("Dragon Ball", StandardCharsets.UTF_8);
            String url1 = BASE_URL + "/search?query=" + q1 + "&type=series";

            JSONObject json1 = getRequest(url1);

            if(json1 != null && json1.has("data")){
                JSONArray arr = json1.getJSONArray("data");
                int contador = 0;

                System.out.println("Resultados filtrados (excluyendo spin-offs no canónicos):");

                // Recorremos los resultados y aplicamos un filtro lógico
                for(int i=0; i<arr.length(); i++){
                    String name = arr.getJSONObject(i).optString("name", "");
                    String n = name.toLowerCase();

                    // Filtramos para quedarnos solo con las series principales
                    // Descartamos: Heroes, Evolution (mala), Abridged (parodia), etc.
                    if(n.contains("dragon ball")
                            && !n.contains("heroes")
                            && !n.contains("evolution")
                            && !n.contains("abridged")
                            && !n.contains("kai")
                            && !n.contains("quest")
                            && !n.contains("gamer")
                            && !n.contains(" af")) {

                        contador++;
                        System.out.println("- " + name);
                    }
                }
                System.out.println("Total de series principales encontradas: " + contador);
            }

            // -----------------------------------------------------------
            // PREGUNTA 2: URL del Poster de la serie original (1986)
            // -----------------------------------------------------------
            System.out.println("\n--- 2. OBTENCION DEL POSTER (SERIE 1986) ---");

            // Usamos el ID conocido de Dragon Ball (76666) y pedimos datos extendidos
            String idSerie = "76666";
            String url2 = BASE_URL + "/series/" + idSerie + "/extended";
            JSONObject json2 = getRequest(url2);

            if(json2 != null && json2.has("data")){
                JSONObject data = json2.getJSONObject("data");
                // Extraemos la URL de la imagen principal
                String posterUrl = data.optString("image", "No disponible");
                System.out.println("URL del Poster obtenida de la API: " + posterUrl);
            }

            // -----------------------------------------------------------
            // PREGUNTA 3: Datos del primer episodio de la Temporada 3
            // -----------------------------------------------------------
            System.out.println("\n--- 3. DATOS DEL EPISODIO (T3 E1) ---");

            // Pedimos los episodios en español (spa)
            String url3 = BASE_URL + "/series/" + idSerie + "/episodes/default/spa?page=0";
            JSONObject json3 = getRequest(url3);

            if(json3 != null && json3.has("data")){
                JSONObject dataObj = json3.getJSONObject("data");
                JSONArray eps = dataObj.optJSONArray("episodes");

                if(eps != null){
                    boolean encontrado = false;
                    for(int i=0; i<eps.length(); i++){
                        JSONObject ep = eps.getJSONObject(i);
                        // Buscamos coincidencia exacta de temporada y número
                        if(ep.getInt("seasonNumber") == 3 && ep.getInt("number") == 1){
                            System.out.println("Nombre: " + ep.optString("name"));
                            System.out.println("Fecha Emisión: " + ep.optString("aired"));
                            System.out.println("Descripción: " + ep.optString("overview"));
                            encontrado = true;
                            break;
                        }
                    }
                    if(!encontrado) System.out.println("El episodio no estaba en la primera página de resultados.");
                }
            }

            // -----------------------------------------------------------
            // PREGUNTA 4: Actor de Goku en 'Dragonball Evolution'
            // -----------------------------------------------------------
            System.out.println("\n--- 4. BUSQUEDA DE ACTOR (DRAGONBALL EVOLUTION) ---");

            // Paso A: Buscar el ID de la película
            String q4 = URLEncoder.encode("Dragonball Evolution", StandardCharsets.UTF_8);
            String url4 = BASE_URL + "/search?query=" + q4 + "&type=movie";
            JSONObject json4 = getRequest(url4);

            if (json4 != null && json4.has("data")) {
                JSONArray dataPelis = json4.getJSONArray("data");
                if (dataPelis.length() > 0) {
                    // Limpiamos el ID quitando el prefijo "movie-" si existe
                    String rawId = dataPelis.getJSONObject(0).getString("id");
                    String cleanId = rawId.replace("movie-", "");

                    // Paso B: Obtener el reparto (extended)
                    String urlReparto = BASE_URL + "/movies/" + cleanId + "/extended";
                    JSONObject jsonReparto = getRequest(urlReparto);

                    if (jsonReparto != null && jsonReparto.has("data")) {
                        JSONArray reparto = jsonReparto.getJSONObject("data").optJSONArray("characters");

                        String idActor = "";
                        // Recorremos el reparto buscando al personaje "Goku"
                        for(int i=0; i<reparto.length(); i++){
                            JSONObject c = reparto.getJSONObject(i);
                            if(c.optString("name").contains("Goku")){
                                System.out.println("Actor encontrado: " + c.optString("personName"));
                                idActor = c.optString("peopleId");
                                break;
                            }
                        }

                        // Paso C: Contar producciones del actor
                        if(!idActor.isEmpty()){
                            String urlActor = BASE_URL + "/people/" + idActor + "/extended";
                            JSONObject jsonActor = getRequest(urlActor);
                            int count = 0;
                            // Contamos cuántos items hay en su lista de personajes
                            if(jsonActor != null && jsonActor.has("data") && jsonActor.getJSONObject("data").has("characters")){
                                count = jsonActor.getJSONObject("data").getJSONArray("characters").length();
                            }
                            System.out.println("Número total de producciones registradas: " + count);
                        }
                    }
                }
            }

            // -----------------------------------------------------------
            // PREGUNTA 5: Mejor película USA de 2005
            // -----------------------------------------------------------
            System.out.println("\n--- 5. MEJOR PELICULA USA 2005 (POR SCORE) ---");

            // Utilizamos el endpoint de filtrado ordenando por puntuación (score)
            String url5 = BASE_URL + "/movies/filter?country=usa&lang=eng&sort=score&year=2005";
            JSONObject json5 = getRequest(url5);

            if(json5 != null && json5.has("data")){
                // El primer resultado es el mejor puntuado debido al sort
                JSONObject winner = json5.getJSONArray("data").getJSONObject(0);
                System.out.println("Película con mayor score: " + winner.getString("name"));
                System.out.println("Puntuación: " + winner.optDouble("score"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Método auxiliar para realizar peticiones HTTP GET y parsear la respuesta a JSON
    public static JSONObject getRequest(String urlString) {
        try {
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Authorization", "Bearer " + TOKEN);
            conn.setRequestProperty("Accept", "application/json");
            conn.setRequestProperty("Accept-Language", "es"); // Importante para descripciones en español

            if(conn.getResponseCode() != 200){
                System.err.println("Error en la petición: HTTP " + conn.getResponseCode());
                return null;
            }

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String line;
            StringBuilder content = new StringBuilder();
            while ((line = in.readLine()) != null) {
                content.append(line);
            }
            in.close();
            return new JSONObject(content.toString());
        } catch (Exception e) {
            return null;
        }
    }
}
