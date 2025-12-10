package exercicio03.client;

import exercicio03.dto.CepResponseDTO;

public interface ViaCepClient {
    CepResponseDTO buscarPorCep(String cep);
    CepResponseDTO[] buscarPorEndereco(String uf, String cidade, String logradouro);
}
