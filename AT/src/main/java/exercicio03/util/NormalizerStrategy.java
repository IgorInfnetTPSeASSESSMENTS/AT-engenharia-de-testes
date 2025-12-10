package exercicio03.util;

import java.text.Normalizer;

public final class NormalizerStrategy {

    private NormalizerStrategy() {}

    public static String removerAcentos(String texto) {
        if (texto == null) return null;
        return Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("[\\p{InCombiningDiacriticalMarks}]", "");
    }

    public static String limparEspacos(String texto) {
        if (texto == null) return null;
        return texto.trim().replaceAll(" +", " ");
    }

    public static String normalizeForViaCep(String texto) {
        if (texto == null) return null;
        String clean = removerAcentos(limparEspacos(texto));
        // ViaCEP espera espaços como %20 — a codificação é feita no client
        return clean;
    }
}

