package exercicio03.vo;

import java.util.Objects;

public final class Uf {

    private final String value;

    private Uf(String v) { this.value = v; }

    public static Uf of(String raw) {
        if (raw == null) throw new IllegalArgumentException("UF não pode ser nula.");
        String trimmed = raw.trim();
        if (!trimmed.matches("^[A-Za-z]{2}$")) {
            throw new IllegalArgumentException("UF inválida. Deve ter 2 letras.");
        }
        return new Uf(trimmed.toUpperCase());
    }

    public String value() { return value; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Uf)) return false;
        Uf uf = (Uf) o; return Objects.equals(value, uf.value);
    }
    @Override public int hashCode() { return Objects.hash(value); }
}

