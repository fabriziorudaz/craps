package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class juego {

    private static final Random random = new Random();
    private static JLabel resultadoLabel;
    private static JLabel dado1Label;
    private static JLabel dado2Label;
    private static JButton tirarButton;
    private static JButton nuevoJuegoButton;
    private static int punto = 0;
    private static boolean primeraTirada = true;
    private static ImageIcon[] dadosIcons; // Array para íconos de dados

    public static void main(String[] args) {
        // Cargar íconos de dados con depuración
        cargarDadosIcons();

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Juego de Craps");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 400);
            frame.setLayout(new BorderLayout()); // Cambiado a BorderLayout para centrar

            resultadoLabel = new JLabel("¡Bienvenido! Presiona 'Tirar' para empezar.", SwingConstants.CENTER); // Centrado
            JPanel dadosPanel = new JPanel(new FlowLayout(FlowLayout.CENTER)); // Panel para dados, centrado
            dado1Label = new JLabel();
            dado2Label = new JLabel();
            dadosPanel.add(dado1Label);
            dadosPanel.add(dado2Label);

            JPanel botonesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER)); // Panel para botones, centrado
            tirarButton = new JButton("Tirar Dados");
            nuevoJuegoButton = new JButton("Nuevo Juego");
            botonesPanel.add(tirarButton);
            botonesPanel.add(nuevoJuegoButton);

            tirarButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    jugarRondaGrafica();
                }
            });

            nuevoJuegoButton.addActionListener(e -> reiniciarJuego());

            frame.add(resultadoLabel, BorderLayout.NORTH); // Resultados arriba
            frame.add(dadosPanel, BorderLayout.CENTER); // Dados en el centro
            frame.add(botonesPanel, BorderLayout.SOUTH); // Botones abajo
            frame.setVisible(true);
        });
    }

    private static void cargarDadosIcons() {
        dadosIcons = new ImageIcon[7]; // Índices 1-6 para dados
        for (int i = 1; i <= 6; i++) {
            try {
                dadosIcons[i] = new ImageIcon("src/images/" + i + ".png");
                if (dadosIcons[i].getImageLoadStatus() == MediaTracker.COMPLETE) {
                    System.out.println("Imagen dado" + i + ".png cargada correctamente.");
                } else {
                    System.out.println("Error al cargar imagen dado" + i + ".png (estado: " + dadosIcons[i].getImageLoadStatus() + ").");
                    dadosIcons[i] = null;
                }
            } catch (Exception e) {
                System.out.println("Excepción al cargar imagen dado" + i + ".png: " + e.getMessage());
                dadosIcons[i] = null;
            }
        }
    }

    private static void jugarRondaGrafica() {
        int dado1 = tirarDado();
        int dado2 = tirarDado();
        int suma = dado1 + dado2;

        // Mostrar imágenes de dados si están disponibles, sino texto
        if (dadosIcons[dado1] != null) {
            dado1Label.setIcon(dadosIcons[dado1]);
            dado1Label.setText("");
            System.out.println("Mostrando imagen para dado 1: " + dado1);
        } else {
            dado1Label.setIcon(null);
            dado1Label.setText("Dado 1: " + dado1);
            System.out.println("Usando texto para dado 1: " + dado1);
        }

        if (dadosIcons[dado2] != null) {
            dado2Label.setIcon(dadosIcons[dado2]);
            dado2Label.setText("");
            System.out.println("Mostrando imagen para dado 2: " + dado2);
        } else {
            dado2Label.setIcon(null);
            dado2Label.setText("Dado 2: " + dado2);
            System.out.println("Usando texto para dado 2: " + dado2);
        }

        resultadoLabel.setText("Tiraste: " + dado1 + " + " + dado2 + " = " + suma);

        if (primeraTirada) {
            if (suma == 7 || suma == 11) {
                resultadoLabel.setText(resultadoLabel.getText() + " ¡Ganaste en la primera tirada!");
                primeraTirada = false;
            } else if (suma == 2 || suma == 3 || suma == 12) {
                resultadoLabel.setText(resultadoLabel.getText() + " ¡Perdiste en la primera tirada!");
                primeraTirada = false;
            } else {
                punto = suma;
                resultadoLabel.setText(resultadoLabel.getText() + " El punto es: " + punto + ". Sigue tirando hasta repetirlo o sacar 7.");
                primeraTirada = false;
            }
        } else {
            if (suma == punto) {
                resultadoLabel.setText(resultadoLabel.getText() + " ¡Ganaste! Repetiste el punto.");
                primeraTirada = true;
            } else if (suma == 7) {
                resultadoLabel.setText(resultadoLabel.getText() + " ¡Perdiste! Sacaste 7 antes del punto.");
                primeraTirada = true;
            }
        }
    }

    private static void reiniciarJuego() {
        punto = 0;
        primeraTirada = true;
        resultadoLabel.setText("¡Nuevo juego! Presiona 'Tirar' para empezar.");
        dado1Label.setIcon(null);
        dado1Label.setText("");
        dado2Label.setIcon(null);
        dado2Label.setText("");
    }

    private static int tirarDado() {
        return random.nextInt(6) + 1;
    }
}