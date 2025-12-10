package exercicio03.vo;

import exercicio03.util.NormalizerStrategy;

import java.util.Objects;

public final class Logradouro {

    private final String value;

    private Logradouro(String v) { this.value = v; }

    public static Logradouro of(String raw) {
        if (raw == null) throw new IllegalArgumentException("Logradouro não pode ser nulo.");
        String cleaned = NormalizerStrategy.normalizeForViaCep(raw);
        if (cleaned.isBlank()) throw new IllegalArgumentException("Logradouro inválido.");
        return new Logradouro(cleaned);
    }

    public String value() { return value; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Logradouro)) return false;
        Logradouro that = (Logradouro) o; return Objects.equals(value, that.value);
    }
    @Override public int hashCode() { return Objects.hash(value); }
}

