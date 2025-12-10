package exercicio03.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CepResponseDTO {

    @JsonProperty("cep")
    public String cep;

    @JsonProperty("logradouro")
    public String logradouro;

    @JsonProperty("complemento")
    public String complemento;

    @JsonProperty("bairro")
    public String bairro;

    @JsonProperty("localidade")
    public String localidade;

    @JsonProperty("uf")
    public String uf;

    public CepResponseDTO() {}

    public CepResponseDTO(String cep,
                          String logradouro,
                          String complemento,
                          String bairro,
                          String localidade,
                          String uf) {
        this.cep = cep;
        this.logradouro = logradouro;
        this.complemento = complemento;
        this.bairro = bairro;
        this.localidade = localidade;
        this.uf = uf;
    }

    public String getCep() {
        return cep;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public String getComplemento() {
        return complemento;
    }

    public String getBairro() {
        return bairro;
    }

    public String getLocalidade() {
        return localidade;
    }

    public String getUf() {
        return uf;
    }

    @Override
    public String toString() {
        return "CepResponseDTO{" +
                "cep='" + cep + '\'' +
                ", logradouro='" + logradouro + '\'' +
                ", complemento='" + complemento + '\'' +
                ", bairro='" + bairro + '\'' +
                ", localidade='" + localidade + '\'' +
                ", uf='" + uf + '\'' +
                '}';
    }
}
