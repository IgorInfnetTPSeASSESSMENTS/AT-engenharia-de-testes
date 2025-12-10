package exercicio03.vo;

import exercicio03.util.NormalizerStrategy;

import java.util.Objects;

public final class Cidade {

    private final String value;

    private Cidade(String v) { this.value = v; }

    public static Cidade of(String raw) {
        if (raw == null) throw new IllegalArgumentException("Cidade não pode ser nula.");
        String cleaned = NormalizerStrategy.normalizeForViaCep(raw);
        if (cleaned.isBlank()) throw new IllegalArgumentException("Cidade inválida.");
        return new Cidade(cleaned);
    }

    public String value() { return value; }
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cidade)) return false;
        Cidade cidade = (Cidade) o; return Objects.equals(value, cidade.value);
    }
    @Override public int hashCode() { return Objects.hash(value); }
}

