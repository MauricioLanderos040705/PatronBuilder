package view;

import controller.ComputadoraController;
import model.Computadora;

import java.util.Scanner;

public class ComputadoraView {

    private Scanner scanner = new Scanner(System.in);
    private ComputadoraController controller = new ComputadoraController();

    public void iniciar() {

        System.out.println("=== CONFIGURADOR DE COMPUTADORA ===");

        System.out.print("Procesador: ");
        String procesador = scanner.nextLine();

        System.out.print("RAM: ");
        String ram = scanner.nextLine();

        System.out.print("Almacenamiento: ");
        String almacenamiento = scanner.nextLine();

        System.out.print("Tarjeta Gráfica (opcional): ");
        String grafica = scanner.nextLine();

        System.out.print("Sistema Operativo (opcional): ");
        String so = scanner.nextLine();

        
            Computadora computadora = controller.crearComputadora(
                    procesador, ram, almacenamiento, grafica, so);
            

            System.out.println(computadora);

            
    }
}