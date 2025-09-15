import javax.swing.*;
import java.awt.*;

    public class CalculadoraGUI extends JFrame {
        private JTextField campoNum1, campoNum2, campoResultado;
        private JButton btnSuma, btnResta, btnMultiplicacion, btnDivision;

        public CalculadoraGUI() {
            setTitle("Calculadora Básica");
            setSize(400, 250);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setLocationRelativeTo(null); // Centrar ventana
            setLayout(new GridLayout(5, 2, 10, 10));

            // Campos de entrada
            add(new JLabel("Número 1:"));
            campoNum1 = new JTextField();
            add(campoNum1);

            add(new JLabel("Número 2:"));
            campoNum2 = new JTextField();
            add(campoNum2);

            // Botones de operaciones
            btnSuma = new JButton("Suma");
            btnResta = new JButton("Resta");
            btnMultiplicacion = new JButton("Multiplicación");
            btnDivision = new JButton("División");

            add(btnSuma);
            add(btnResta);
            add(btnMultiplicacion);
            add(btnDivision);

            // Campo de resultado
            add(new JLabel("Resultado:"));
            campoResultado = new JTextField();
            campoResultado.setEditable(false);
            add(campoResultado);

            // Acciones de los botones
            btnSuma.addActionListener(e -> ejecutarOperacion(1));
            btnResta.addActionListener(e -> ejecutarOperacion(2));
            btnMultiplicacion.addActionListener(e -> ejecutarOperacion(3));
            btnDivision.addActionListener(e -> ejecutarOperacion(4));
        }

        private void ejecutarOperacion(int opcion) {
            try {
                double num1 = Double.parseDouble(campoNum1.getText());
                double num2 = Double.parseDouble(campoNum2.getText());
                Operacion operacion = null;

                switch (opcion) {
                    case 1 -> operacion = new Suma(num1, num2);
                    case 2 -> operacion = new Resta(num1, num2);
                    case 3 -> operacion = new Multiplicacion(num1, num2);
                    case 4 -> operacion = new Division(num1, num2);
                }

                if (operacion != null) {
                    campoResultado.setText(String.valueOf(operacion.calcular()));
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "⚠️ Ingrese números válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (ArithmeticException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        public static void main(String[] args) {
            SwingUtilities.invokeLater(() -> new CalculadoraGUI().setVisible(true));
        }
    }
