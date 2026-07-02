package org.example;

import java.util.Objects;

public abstract class Circulo implements FigGeometrica2D{
    private boolean ativo;
    private double raio;


    public Circulo(double raio) {
        this.raio = raio;
        ativo = true;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Circulo circulo = (Circulo) o;
        return Double.compare(raio, circulo.raio) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(raio);
    }
}


