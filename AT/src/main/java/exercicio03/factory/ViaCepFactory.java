package exercicio03.factory;

import exercicio03.adapter.HttpAdapter;
import exercicio03.adapter.JavaHttpAdapter;
import exercicio03.client.ViaCepClient;
import exercicio03.client.ViaCepClientImplementation;
import exercicio03.service.ViaCepService;

public final class ViaCepFactory {

    public static ViaCepService createService() {
        HttpAdapter adapter = new JavaHttpAdapter();
        ViaCepClient client = new ViaCepClientImplementation(adapter);
        return new ViaCepService(client);
    }
}

