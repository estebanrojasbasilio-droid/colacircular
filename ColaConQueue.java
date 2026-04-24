
import java.util.Queue;
import java.util.Scanner;
import java.util.LinkedList;

public class ColaConQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> cola = new LinkedList<>();

        int opcion;

        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Encolar");
            System.out.println("2. Desencolar");
            System.out.println("3. Mostrar");
            System.out.println("4. Ver frente");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese valor: ");
                    int valor = sc.nextInt();
                    cola.offer(valor); // insertar
                    System.out.println("Elemento agregado: " + valor);
                    break;

                case 2:
                    if (cola.isEmpty()) {
                        System.out.println("La cola está vacía");
                    } else {
                        int eliminado = cola.poll(); // eliminar
                        System.out.println("Elemento eliminado: " + eliminado);
                    }
                    break;

                case 3:
                    if (cola.isEmpty()) {
                        System.out.println("La cola está vacía");
                    } else {
                        System.out.println("Cola: " + cola);
                    }
                    break;

                case 4:
                    if (cola.isEmpty()) {
                        System.out.println("La cola está vacía");
                    } else {
                        System.out.println("Frente: " + cola.peek());
                    }
                    break;

                case 5:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 5);

        sc.close();
    }
}
