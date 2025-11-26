import java.util.Random;
import java.util.Scanner;

public class CrapsGame {
    private static final Random random = new Random();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("¡Bienvenido al juego de Craps!");
        boolean jugarDeNuevo = true;

        while (jugarDeNuevo) {
            jugarRonda();
            System.out.print("¿Quieres jugar otra ronda? (s/n): ");
            String respuesta = scanner.nextLine().toLowerCase();
            jugarDeNuevo = respuesta.equals("s") || respuesta.equals("si");
        }
        System.out.println("¡Gracias por jugar!");
    }

    private static void jugarRonda() {
        System.out.println("\n--- Nueva ronda ---");
        int dado1 = tirarDado();
        int dado2 = tirarDado();
        int suma = dado1 + dado2;

        System.out.println("Tiraste: " + dado1 + " + " + dado2 + " = " + suma);

        if (suma == 7 || suma == 11) {
            System.out.println("¡Ganaste en la primera tirada!");
            return;
        } else if (suma == 2 || suma == 3 || suma == 12) {
            System.out.println("¡Perdiste en la primera tirada!");
            return;
        } else {
            int punto = suma;
            System.out.println("El punto es: " + punto + ". Sigue tirando hasta que lo repitas o saques 7.");

            while (true) {
                System.out.print("Presiona Enter para tirar de nuevo...");
                scanner.nextLine(); // Espera entrada del usuario

                dado1 = tirarDado();
                dado2 = tirarDado();
                suma = dado1 + dado2;
                System.out.println("Tiraste: " + dado1 + " + " + dado2 + " = " + suma);

                if (suma == punto) {
                    System.out.println("¡Ganaste! Repetiste el punto.");
                    return;
                } else if (suma == 7) {
                    System.out.println("¡Perdiste! Sacaste 7 antes del punto.");
                    return;
                }
            }
        }
    }

    private static int tirarDado() {
        return random.nextInt(6) + 1; // Número aleatorio entre 1 y 6
    }

