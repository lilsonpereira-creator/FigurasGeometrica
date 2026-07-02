package org.example;

import java.util.Objects;

public abstract class Quadrado implements FigGeometrica2D {
    private boolean ativo;
    private double lado;

    public Quadrado(double lado) {
        this.lado = lado;
        ativo = true;
    }

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Quadrado quadrado = (Quadrado) o;
        return Double.compare(lado, quadrado.lado) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(lado);
    }
}
