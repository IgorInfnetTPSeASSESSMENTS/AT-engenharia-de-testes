package exercicio03.service;

import exercicio03.client.ViaCepClient;
import exercicio03.dto.CepResponseDTO;
import exercicio03.exception.InvalidInputException;
import exercicio03.vo.Cep;
import exercicio03.vo.Uf;
import exercicio03.vo.Cidade;
import exercicio03.vo.Logradouro;

public class ViaCepService {

    private final ViaCepClient client;

    public ViaCepService(ViaCepClient client) {
        this.client = client;
    }

    public CepResponseDTO buscarPorCep(String rawCep) {
        try {
            Cep cep = Cep.of(rawCep);
            return client.buscarPorCep(cep.value());
        } catch (IllegalArgumentException ex) {
            throw new InvalidInputException(ex.getMessage());
        }
    }

    public CepResponseDTO[] buscarPorEndereco(String rawUf, String rawCidade, String rawLogradouro) {
        try {
            Uf uf = Uf.of(rawUf);
            Cidade cidade = Cidade.of(rawCidade);
            Logradouro log = Logradouro.of(rawLogradouro);
            return client.buscarPorEndereco(uf.value(), cidade.value(), log.value());
        } catch (IllegalArgumentException ex) {
            throw new InvalidInputException(ex.getMessage());
        }
    }
}

