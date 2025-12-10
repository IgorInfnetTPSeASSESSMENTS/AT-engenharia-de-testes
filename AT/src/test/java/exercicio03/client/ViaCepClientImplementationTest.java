package exercicio03.client;

import exercicio03.adapter.HttpAdapter;
import exercicio03.dto.CepResponseDTO;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class ViaCepClientImplementationTest {

    @Test
    void buscarPorCep_retornoComErroInexistente_deveRetornarNull() throws Exception {
        HttpAdapter adapter = Mockito.mock(HttpAdapter.class);
        String jsonErro = "{\"erro\": true }";
        Mockito.when(adapter.get(Mockito.anyString())).thenReturn(jsonErro);

        ViaCepClientImplementation client = new ViaCepClientImplementation(adapter);
        CepResponseDTO r = client.buscarPorCep("99999999");
        assertNull(r);
    }
}

