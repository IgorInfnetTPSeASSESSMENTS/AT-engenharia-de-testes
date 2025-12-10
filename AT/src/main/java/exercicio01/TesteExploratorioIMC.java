package exercicio01;

public class TesteExploratorioIMC {

//    public static void main(String[] args) {
//
//        System.out.println("=====================================");
//        System.out.println(" TESTES EXPLORATÓRIOS DO CÁLCULO IMC ");
//        System.out.println("=====================================\n");
//
//        testar(70, 1.75);      // normal
//        testar(50, 1.70);      // magreza leve
//        testar(40, 1.70);      // magreza grave
//        testar(110, 1.70);     // obesidade
//
//        testar(0, 1.75);       // peso zero (inválido)
//        testar(-50, 1.70);     // peso negativo (inválido)
//        testar(80, 0);         // altura zero
//        testar(80, -1.70);     // altura negativa
//
//        testar(200, 1.50);     // aceitável ainda
//        testar(999, 2.81);     // absurdo — deve ser bloqueado
//
//        System.out.println("\n=====================================");
//        System.out.println(" FIM DOS TESTES EXPLORATÓRIOS ");
//        System.out.println("=====================================");
//    }
//
//    private static void testar(double peso, double altura) {
//        System.out.println("-------------------------------------");
//        System.out.printf("Testando peso = %.2f | altura = %.2f\n", peso, altura);
//
//        try {
//            // Verificação ANTES do cálculo
//            String problemaInicial = validarValores(peso, altura);
//            if (!problemaInicial.isEmpty()) {
//                System.out.println("❌ ERRO DETECTADO ANTES DO CÁLCULO: " + problemaInicial);
//                return;
//            }
//
//            double imc = CalculoIMC.calcularPeso(peso, altura);
//            String classe = CalculoIMC.classificarIMC(imc);
//
//            System.out.printf("IMC calculado: %.2f\n", imc);
//            System.out.printf("Classificação retornada: %s\n", classe);
//
//            // Verificação pós-cálculo
//            String erro = verificarErro(imc, classe);
//            if (!erro.isEmpty()) {
//                System.out.println("❌ ERRO DETECTADO: " + erro);
//            }
//
//        } catch (Exception e) {
//            System.out.println("❌ ERRO EXCEÇÃO: " + e.getMessage());
//        }
//    }
//
//    /**
//     * BLOQUEIA valores absurdos explicitamente
//     */
//    private static String validarValores(double peso, double altura) {
//
//        if (peso <= 0)
//            return "Peso inválido (<= 0).";
//
//        if (altura <= 0)
//            return "Altura inválida (<= 0).";
//
//        // ABSURDOS → valores impossíveis fisiologicamente
//        if (peso > 500)
//            return "Peso absurdo (> 500 kg).";
//
//        if (altura > 2.80)
//            return "Altura absurda (> 2.80 m).";
//
//        return "";
//    }
//
//    /**
//     * Verifica inconsistências após o cálculo
//     */
//    private static String verificarErro(double imc, String classe) {
//
//        if (Double.isInfinite(imc))
//            return "IMC infinito — divisão por zero.";
//
//        if (imc <= 0)
//            return "IMC inválido (<= 0).";
//
//        if (imc > 90)
//            return "IMC absurdo (> 90) — resultado deve ser rejeitado.";
//
//        return "";
//    }
}
