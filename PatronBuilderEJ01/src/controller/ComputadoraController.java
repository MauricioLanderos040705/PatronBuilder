package controller;

import builder.ComputadoraBuilder;
import model.Computadora;

public class ComputadoraController {

    public Computadora crearComputadora(
            String procesador,
            String ram,
            String almacenamiento,
            String grafica,
            String so) {

        return new ComputadoraBuilder()
                .setProcesador(procesador)
                .setRAM(ram)
                .setAlmacenamiento(almacenamiento)
                .setTarjetaGrafica(grafica)
                .setSistemaOperativo(so)
                .build();
    }
}