package exercicio03.controller;

import exercicio03.dto.CepResponseDTO;
import exercicio03.service.ViaCepService;

public class ViaCepController {

    private final ViaCepService service;

    public ViaCepController(ViaCepService service) {
        this.service = service;
    }

    public CepResponseDTO getCep(String cep) {
        return service.buscarPorCep(cep);
    }

    public CepResponseDTO[] getEndereco(String uf, String cidade, String logradouro) {
        return service.buscarPorEndereco(uf, cidade, logradouro);
    }
}


