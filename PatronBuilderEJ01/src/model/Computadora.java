package model;

public class Computadora {

     String procesador;
     String ram;
     String almacenamiento;
     String tarjetaGrafica;
     String sistemaOperativo;

    public Computadora(String procesador, String ram, String almacenamiento, String tarjetaGrafica, String sistemaOperativo) {
        this.procesador = procesador;
        this.ram = ram;
        this.almacenamiento = almacenamiento;
        this.tarjetaGrafica = tarjetaGrafica;
        this.sistemaOperativo = sistemaOperativo;
    }

    
    public String toString() {
        return "\nComputadora configurada:\n" +
                "Procesador: " + procesador + "\n" +
                "RAM: " + ram + "\n" +
                "Almacenamiento: " + almacenamiento + "\n" +
                "Tarjeta Gráfica: " + tarjetaGrafica + "\n" +
                "Sistema Operativo: " + sistemaOperativo;
    }
}