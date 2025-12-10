package exercicio03;

import exercicio03.adapter.JavaHttpAdapter;
import exercicio03.client.ViaCepClientImplementation;
import exercicio03.dto.CepResponseDTO;
import exercicio03.service.ViaCepService;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // 🔥 Adapter sendo injetado corretamente
        JavaHttpAdapter httpAdapter = new JavaHttpAdapter();

        // 🔥 Client recebe o adapter
        ViaCepClientImplementation client =
                new ViaCepClientImplementation(httpAdapter);

        // 🔥 Service recebe o client
        ViaCepService service =
                new ViaCepService(client);

        // ================================
        // TESTE 1 - CEP válido
        // ================================
        System.out.println("\n===== TESTE 1: CEP válido =====");

        try {
            CepResponseDTO r = service.buscarPorCep("01001000");
            System.out.println(r);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // ================================
        // TESTE 2 - CEP inválido
        // ================================
        System.out.println("\n===== TESTE 2: CEP inválido =====");

        try {
            service.buscarPorCep("ABC12345");
        } catch (Exception e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        // ================================
        // TESTE 3 - CEP inexistente
        // ================================
        System.out.println("\n===== TESTE 3: CEP inexistente =====");

        try {
            CepResponseDTO r = service.buscarPorCep("99999999");
            System.out.println(r == null ? "CEP inexistente" : r);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // ================================
        // TESTE 4 - Endereço válido
        // ================================
        System.out.println("\n===== TESTE 4: Endereço válido =====");

        try {
            CepResponseDTO[] lista =
                    service.buscarPorEndereco("SP", "Sao Paulo", "Avenida Paulista");

            System.out.println("Quantidade retornada: " + lista.length);
            Arrays.stream(lista).forEach(System.out::println);

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // ================================
        // TESTE 5 - Endereço inexistente
        // ================================
        System.out.println("\n===== TESTE 5: Endereço inexistente =====");

        try {
            CepResponseDTO[] lista =
                    service.buscarPorEndereco("SP", "Sao Paulo", "RuaInexistenteDaSilva");

            System.out.println("Retorno: " + lista.length + " resultados");

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // ================================
        // TESTE 6 - UF inválida
        // ================================
        System.out.println("\n===== TESTE 6: UF inválida =====");

        try {
            service.buscarPorEndereco("SPX", "Sao Paulo", "Avenida Paulista");
        } catch (Exception e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}
