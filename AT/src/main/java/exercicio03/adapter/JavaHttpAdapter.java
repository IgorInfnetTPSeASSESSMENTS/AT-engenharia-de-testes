package exercicio03.adapter;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class JavaHttpAdapter implements HttpAdapter {

    private final HttpClient client;

    public JavaHttpAdapter() {
        this.client = HttpClient.newHttpClient();
    }

    @Override
    public String get(String url) throws Exception {
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> resp = client.send(req, HttpResponse.BodyHandlers.ofString());
        return resp.body();
    }
}
