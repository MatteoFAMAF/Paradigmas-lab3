package httpRequest;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;

/* Esta clase se encarga de realizar efectivamente el pedido de feed al servidor de noticias
 * Leer sobre como hacer una http request en java
 * https://www.baeldung.com/java-http-request
 * */

public class httpRequester {
	
	public String getFeedRss(String urlFeed){

		try {
			// creo la request
			HttpRequest request = HttpRequest.newBuilder(new URI(urlFeed)).timeout(Duration.ofSeconds(10)).GET().build();

			// creo el cliente, el cual se utiliza para efectivamente hacer la request y obtener la response
			HttpClient client = HttpClient.newHttpClient();

			// envio la request y obtengo la response como un string
			HttpResponse<String> response = client.send(request, BodyHandlers.ofString());

			if (response.statusCode() == 200) {
				return response.body();
			} else {
				System.err.println("Request not completed, response status: " + response.statusCode());
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		String feedRssXml = null;
		return feedRssXml;
	}

	public String getFeedReedit(String urlFeed) {
		/*
		 * No implementado
		 */
		String feedReeditJson = null;
		return feedReeditJson;
	}

}
