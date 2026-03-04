package builder;

import model.Computadora;

public class ComputadoraBuilder {

     String procesador;
     String ram;
     String almacenamiento;
     String tarjetaGrafica;
     String sistemaOperativo;

    public ComputadoraBuilder setProcesador(String procesador) {
        this.procesador = procesador;
        return this;
    }

    public ComputadoraBuilder setRAM(String ram) {
        this.ram = ram;
        return this;
    }

    public ComputadoraBuilder setAlmacenamiento(String almacenamiento) {
        this.almacenamiento = almacenamiento;
        return this;
    }

    public ComputadoraBuilder setTarjetaGrafica(String tarjetaGrafica) {
        this.tarjetaGrafica = tarjetaGrafica;
        return this;
    }

    public ComputadoraBuilder setSistemaOperativo(String sistemaOperativo) {
        this.sistemaOperativo = sistemaOperativo;
        return this;
    }

    public Computadora build() {


        return new Computadora(
                procesador,
                ram,
                almacenamiento,
                tarjetaGrafica != null ? tarjetaGrafica : "Integrada",
                sistemaOperativo != null ? sistemaOperativo : "Sin SO"
        );
    }
}