package exercicio03.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import exercicio03.adapter.HttpAdapter;
import exercicio03.dto.CepResponseDTO;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import static exercicio03.util.NormalizerStrategy.normalizeForViaCep;

public class ViaCepClientImplementation implements ViaCepClient {

    private final HttpAdapter http;
    private final ObjectMapper mapper;

    public ViaCepClientImplementation(HttpAdapter httpAdapter) {
        this.http = httpAdapter;
        this.mapper = new ObjectMapper();
    }

    private String encodeForViaCep(String raw) {
        // normalizar + replace espaço por %20 (não usar +)
        String cleaned = normalizeForViaCep(raw);
        return URLEncoder.encode(cleaned, StandardCharsets.UTF_8).replace("+", "%20");
    }

    @Override
    public CepResponseDTO buscarPorCep(String cep) {
        String url = "https://viacep.com.br/ws/" + cep + "/json/";
        try {
            String body = http.get(url).trim();
            if (body.startsWith("<")) throw new RuntimeException("ViaCEP retornou HTML");
            JsonNode json = mapper.readTree(body);
            if (json.has("erro") && json.get("erro").asBoolean()) return null;
            return mapper.treeToValue(json, CepResponseDTO.class);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao consultar ViaCEP: " + e.getMessage(), e);
        }
    }

    @Override
    public CepResponseDTO[] buscarPorEndereco(String uf, String cidade, String logradouro) {
        String cidadeEnc = encodeForViaCep(cidade);
        String logEnc = encodeForViaCep(logradouro);
        String url = "https://viacep.com.br/ws/" + uf + "/" + cidadeEnc + "/" + logEnc + "/json/";
        try {
            String body = http.get(url).trim();
            if (body.startsWith("<")) throw new RuntimeException("ViaCEP retornou HTML");
            if (body.equals("[]")) return new CepResponseDTO[0];
            return mapper.readValue(body, CepResponseDTO[].class);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao consultar ViaCEP: " + e.getMessage(), e);
        }
    }
}
