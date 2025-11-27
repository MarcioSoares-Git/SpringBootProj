package io.gith.arquiteturasspring.arquiteturasspring.montadora;

public class Chave {
    private Montadora motadora;
    private String tipo;

    public Montadora getMotadora() {
        return motadora;
    }

    public void setMotadora(Montadora motadora) {
        this.motadora = motadora;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
