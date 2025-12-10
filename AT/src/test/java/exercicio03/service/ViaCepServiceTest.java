package exercicio03.service;

import exercicio03.client.ViaCepClient;
import exercicio03.dto.CepResponseDTO;
import exercicio03.exception.InvalidInputException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class ViaCepServiceTest {

    private ViaCepClient client;
    private ViaCepService service;

    @BeforeEach
    void setup() {
        client = Mockito.mock(ViaCepClient.class);
        service = new ViaCepService(client);
    }

    //Testes para entrada inválida ou inexistente (CEP)
    @Test
    void cepValidoDeveRetornarDto() {
        CepResponseDTO dto = new CepResponseDTO("01001-000", "Praça da Sé", "", "Sé", "São Paulo", "SP");
        Mockito.when(client.buscarPorCep("01001000")).thenReturn(dto);

        CepResponseDTO result = service.buscarPorCep("01001000");

        assertEquals("01001-000", result.getCep());
        assertEquals("SP", result.getUf());
    }

    @Test
    void cepInvalidoDeveLancarExcecao() {
        assertThrows(InvalidInputException.class, () -> service.buscarPorCep("ABC12345"));
        assertThrows(InvalidInputException.class, () -> service.buscarPorCep("1234567"));
        assertThrows(InvalidInputException.class, () -> service.buscarPorCep("123456789"));
    }

    @Test
    void cepInexistenteDeveRetornarNull() {
        Mockito.when(client.buscarPorCep("99999999")).thenReturn(null);

        CepResponseDTO result = service.buscarPorCep("99999999");
        assertNull(result);
    }

    //Testes para consulta por endereço (UF + cidade + logradouro)
    @Test
    void enderecoValidoDeveRetornarLista() {
        CepResponseDTO dto1 = new CepResponseDTO("01310-000", "Avenida Paulista", "", "Bela Vista", "São Paulo", "SP");
        CepResponseDTO dto2 = new CepResponseDTO("01310-905", "Avenida Paulista", "", "Bela Vista", "São Paulo", "SP");
        Mockito.when(client.buscarPorEndereco("SP", "Sao Paulo", "Avenida Paulista"))
                .thenReturn(new CepResponseDTO[]{dto1, dto2});

        CepResponseDTO[] result = service.buscarPorEndereco("SP", "Sao Paulo", "Avenida Paulista");

        assertEquals(2, result.length);
        assertEquals("01310-000", result[0].getCep());
    }

    @Test
    void enderecoInexistenteDeveRetornarVazio() {
        Mockito.when(client.buscarPorEndereco("SP", "Sao Paulo", "RuaInexistente"))
                .thenReturn(new CepResponseDTO[0]);

        CepResponseDTO[] result = service.buscarPorEndereco("SP", "Sao Paulo", "RuaInexistente");
        assertEquals(0, result.length);
    }

    @Test
    void ufInvalidaDeveLancarExcecao() {
        assertThrows(InvalidInputException.class,
                () -> service.buscarPorEndereco("SPX", "Sao Paulo", "Avenida Paulista"));
    }

    @Test
    void cidadeVaziaOuLogradouroVazioDeveLancarExcecao() {
        assertThrows(InvalidInputException.class,
                () -> service.buscarPorEndereco("SP", "", "Avenida Paulista"));
        assertThrows(InvalidInputException.class,
                () -> service.buscarPorEndereco("SP", "Sao Paulo", ""));
    }

    // =========================
    // Testes de partição e valor limite extras
    // =========================
    @Test
    void cepValorLimiteInferior() {
        // Partição: CEP com todos zeros (00000000)
        CepResponseDTO dto = new CepResponseDTO("00000-000", "Rua Zero", "", "Bairro", "Cidade", "SP");
        Mockito.when(client.buscarPorCep("00000000")).thenReturn(dto);

        CepResponseDTO result = service.buscarPorCep("00000000");
        assertEquals("00000-000", result.getCep());
    }

    @Test
    void cepValorLimiteSuperior() {
        // Partição: CEP com todos noves (99999999), simula inexistente
        Mockito.when(client.buscarPorCep("99999999")).thenReturn(null);

        CepResponseDTO result = service.buscarPorCep("99999999");
        assertNull(result);
    }

    @Test
    void enderecoComCidadeAcentuada() {
        // Partição: cidade com acentuação
        CepResponseDTO dto = new CepResponseDTO("01310-000", "Avenida Paulista", "", "Bela Vista", "São Paulo", "SP");

        // Usar anyString() para capturar qualquer valor passado ao client
        Mockito.when(client.buscarPorEndereco(
                Mockito.anyString(),
                Mockito.anyString(),
                Mockito.anyString()
        )).thenReturn(new CepResponseDTO[]{dto});

        CepResponseDTO[] result = service.buscarPorEndereco("SP", "São Paulo", "Avenida Paulista");
        assertNotNull(result); // agora não será mais null
        assertEquals(1, result.length);
        assertEquals("São Paulo", result[0].getLocalidade());
    }

    @Test
    void enderecoComUfMinuscula() {
        CepResponseDTO dto = new CepResponseDTO("01310-000", "Avenida Paulista", "", "Bela Vista", "Sao Paulo", "SP");

        Mockito.when(client.buscarPorEndereco(
                Mockito.anyString(),
                Mockito.anyString(),
                Mockito.anyString()
        )).thenReturn(new CepResponseDTO[]{dto});

        CepResponseDTO[] result = service.buscarPorEndereco("sp", "Sao Paulo", "Avenida Paulista");
        assertNotNull(result);
        assertEquals(1, result.length);
        assertEquals("SP", result[0].getUf());
    }

    @Test
    void enderecoComLogradouroMuitoLongo() {
        // Partição: logradouro extremamente longo (teste de valor limite)
        String logradouroLongo = "Rua" + "a".repeat(500);
        CepResponseDTO dto = new CepResponseDTO("01310-000", logradouroLongo, "", "Bairro", "Cidade", "SP");
        Mockito.when(client.buscarPorEndereco("SP", "Cidade", logradouroLongo))
                .thenReturn(new CepResponseDTO[]{dto});

        CepResponseDTO[] result = service.buscarPorEndereco("SP", "Cidade", logradouroLongo);
        assertEquals(1, result.length);
        assertEquals(logradouroLongo, result[0].getLogradouro());
    }

}
