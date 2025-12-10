package exercicio03.vo;

import java.util.Objects;

public final class Cep {

    private final String value;

    private Cep(String value) {
        this.value = value;
    }

    public static Cep of(String raw) {
        if (raw == null) throw new IllegalArgumentException("CEP não pode ser nulo.");
        String trimmed = raw.trim();
        if (!trimmed.matches("^\\d{8}$")) {
            throw new IllegalArgumentException("CEP inválido. Deve conter exatamente 8 dígitos.");
        }
        return new Cep(trimmed);
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cep)) return false;
        Cep cep = (Cep) o;
        return Objects.equals(value, cep.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}

