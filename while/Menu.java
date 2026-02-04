import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        float area, base, altura, lado, basemayor;
        char opc;

        do {
            System.out.println("Elija la opcion que desea usar:");
            System.out.println("1 Sacar el area de un Triangulo");
            System.out.println("2 Sacar el area de un Trapecio");
            System.out.println("3 Sacar el area de un Cuadrado");
            System.out.println("S Para Salir");
            opc = sc.next().charAt(0);

            switch (opc) {
                case '1':
                    System.out.println("Ingrese la altura de su triangulo:");
                    altura = sc.nextFloat();
                    System.out.println("Ingrese la base de su triangulo:");
                    base = sc.nextFloat();
                    area = (base * altura) / 2;
                    System.out.println("El area es: " + area);
                    break;
                case '2':
                    System.out.println("Ingrese la altura de su Trapecio:");
                    altura = sc.nextFloat();
                    System.out.println("Ingrese la base menor de su Trapecio:");
                    base = sc.nextFloat();
                    System.out.println("Ingrese la base mayor de su Trapecio:");
                    basemayor = sc.nextFloat();
                    area = ((basemayor + base) * altura) / 2;
                    System.out.println("El area es: " + area);
                    break;
                case '3':
                    System.out.println("Ingrese el lado de su Cuadrado:");
                    lado = sc.nextFloat();
                    area = lado * lado;
                    System.out.println("El area es: " + area);
                    break;
                case 's':
                case 'S':
                    System.out.println("Programa finalisado");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }

        } while (opc != 'S' && opc != 's');

    }
}