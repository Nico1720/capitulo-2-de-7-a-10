import javax.swing.*;

public class tp2_10 extends JFrame {

    public tp2_10() {
        setTitle("Detector de Capicúa (Secuencial)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton btnCalcular = new JButton("Evaluar Número");
        JLabel resultLabel = new JLabel("Resultado: Esperando número...");

        btnCalcular.addActionListener(e -> {
            try {
                String input = JOptionPane.showInputDialog("Ingrese un número entre 0 y 9999:");
                int numero = Integer.parseInt(input);

                int miles = numero / 1000;
                int cientos = (numero / 100) % 10;
                int decenas = (numero / 10) % 10;
                int unidades = numero % 10;

                int numeroInvertido = (unidades * 1000) + (decenas * 100) + (cientos * 10) + miles;

                int diferencia = Math.abs(numero - numeroInvertido);
                int esDiferente = Math.min(1, diferencia);

                String[] respuestas = {"SÍ es un número capicúa", "NO es un número capicúa"};
                String resultadoFinal = respuestas[esDiferente];

                resultLabel.setText(String.format("El número %d -> %s", numero, resultadoFinal));

            } catch (NumberFormatException ex) {
                resultLabel.setText("Error: Ingrese un número entero válido.");
            }
        });

        JPanel panel = new JPanel();
        panel.add(btnCalcular);
        panel.add(resultLabel);

        add(panel);
        
        setSize(450, 100);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new tp2_10().setVisible(true);
        });
    }
}