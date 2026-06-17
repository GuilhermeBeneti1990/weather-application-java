import org.json.JSONObject;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Paths;

public class WeatherApplication {

	public static String getWeatherData(String city) throws Exception {
		String apiKey = Files.readString(Paths.get("api-key.txt")).trim();

		String cityNameFormatted = URLEncoder.encode(city, StandardCharsets.UTF_8);
		String apiUrl = "http://api.weatherapi.com/v1/current.json?key=" + apiKey + "&q=" + cityNameFormatted;
		HttpRequest request = HttpRequest.newBuilder()
								.uri(URI.create(apiUrl))
								.build();

		HttpClient client = HttpClient.newHttpClient();

		HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

		return response.body();
	}

	public static void showWeatherData(String data) {
		// System.out.println("Dados originais obtidos no site metereológico: " + data);

		JSONObject dataJson = new JSONObject(data);
		JSONObject weatherInfo = dataJson.getJSONObject("current");

		String city = dataJson.getJSONObject("location").getString("name");
		String country = dataJson.getJSONObject("location").getString("country");

		String weatherCondition = weatherInfo.getJSONObject("condition").getString("text");
		int humidity = weatherInfo.getInt("humidity");
		float windVelocity = weatherInfo.getFloat("wind_kph");
		float atmPressure = weatherInfo.getFloat("pressure_mb");
		float feelsLike = weatherInfo.getFloat("feelslike_c");
		float currentTmp = weatherInfo.getFloat("temp_c");

		String dateTimeString = weatherInfo.getString("last_updated");

		System.out.println("Informações Metereológicas para " + city + ", " + country);
		System.out.println("Data e Hora: " + dateTimeString);
		System.out.println("Temperatura Atual: " + currentTmp + "C");
		System.out.println("Sensação Térmica: " + feelsLike + "C");
		System.out.println("Condição do Tempo: " + weatherCondition);
		System.out.println("Umidade: " + humidity + "%");
		System.out.println("Velocidade do vento: " + windVelocity + "km/h");
		System.out.println("Pressão Atmosférica: " + atmPressure + "mb");
	}
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Digite o nome da cidade: ");
		String city = scanner.nextLine();

		try {
			String weatherData = getWeatherData(city);

			if(weatherData.contains("\"error\"")) {
				JSONObject errorJson = new JSONObject(weatherData);
				System.out.println("Erro: " + errorJson.getJSONObject("error").getString("message"));
			} else if(weatherData.contains("\"code\":1006")) {
				System.out.println("Localização não encontrada. Por favor, tente novamente.");
			} else {
				showWeatherData(weatherData);
			}
		} catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
}