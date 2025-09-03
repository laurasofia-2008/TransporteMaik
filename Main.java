import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("¿Qué vehículo desea registrar? (carro/moto/bicicleta): ");
        String tipo = sc.nextLine().toLowerCase();

        System.out.println("Ingrese la marca: ");
        String marca = sc.nextLine();

        System.out.println("Ingrese el modelo: ");
        String modelo = sc.nextLine();

        System.out.println("Ingrese la velocidad máxima: ");
        int velocidad = sc.nextInt();

        Transporte vehiculo = null;

        switch (tipo) {
            case "carro":
                vehiculo = new Carro(marca, modelo, velocidad);
                break;
            case "moto":
                vehiculo = new Moto(marca, modelo, velocidad);
                break;
            case "bicicleta":
                vehiculo = new Bicicleta(marca, modelo, velocidad);
                break;
            default:
                System.out.println("Tipo de vehículo no válido.");
                System.exit(0);
        }

        vehiculo.arrancar();
        vehiculo.tipoCombustible();
        vehiculo.mostrarInformacion();
        vehiculo.detener();
    }
}
