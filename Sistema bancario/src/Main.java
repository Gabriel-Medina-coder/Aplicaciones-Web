import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Depositar depositar = new Depositar();
        Retirar retirar = new Retirar();

        int opcion;
        double saldo;
        double cantidad;
        saldo = 50;

        do{
            System.out.println("<==================MENÚ==============>");
            System.out.println("1) Depositar");
            System.out.println("2) Retirar");
            System.out.println("3) Consultar");
            System.out.println("4) Salir");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:

                    do {
                        System.out.println("Ingresa la cantidad del deposito (Debe ser positivo)");
                        cantidad = sc.nextDouble();
                    }while (cantidad <= 0);;

                    saldo = depositar.depositar(cantidad,saldo);

                    System.out.printf("Saldo: %.2f%n", saldo);
                    break;
                case 2:
                    do {
                        System.out.printf("Ingresa la cantidad a retirar");
                        cantidad = sc.nextDouble();
                    }while (cantidad >saldo);

                    saldo=retirar.retirar(cantidad,saldo);

                    System.out.println();
                    System.out.printf("Saldo: %.2f%n", saldo);
                    break;
                case 3:
                    System.out.println("===================SALDO ACTUAL===================");
                    System.out.println();
                    System.out.printf("Saldo: %.2f%n", saldo);
                    break;
                case 4:
                    break;
                    default:
                        System.out.println("ERROR:opcion incorrecta");
            }

        }while(opcion!=4);


    }
}