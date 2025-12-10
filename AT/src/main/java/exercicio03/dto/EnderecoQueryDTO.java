package exercicio03.dto;

public class EnderecoQueryDTO {

    public String uf;
    public String cidade;
    public String logradouro;

    public EnderecoQueryDTO(String uf, String cidade, String logradouro) {
        this.uf = uf;
        this.cidade = cidade;
        this.logradouro = logradouro;
    }

    @Override
    public String toString() {
        return "EnderecoQueryDTO{" +
                "uf='" + uf + '\'' +
                ", cidade='" + cidade + '\'' +
                ", logradouro='" + logradouro + '\'' +
                '}';
    }
}
