
import javax.swing.*;
import java.awt.*;

public class TelaEntrada extends JFrame {

    JTextField campoPeso;
    JTextField campoAltura;
    JButton botaoCalcular;

    public TelaEntrada() {

        setTitle("Calculadora de IMC");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Peso (kg):"));
        campoPeso = new JTextField();
        add(campoPeso);

        add(new JLabel("Altura (m):"));
        campoAltura = new JTextField();
        add(campoAltura);

        add(new JLabel(""));
        botaoCalcular = new JButton("Calcular IMC");
        add(botaoCalcular);

        // Ação do botão
        botaoCalcular.addActionListener(e -> {

            try {

                double peso = Double.parseDouble(
                    campoPeso.getText().trim().replace(",", ".")
                );

                double altura = Double.parseDouble(
                    campoAltura.getText().trim().replace(",", ".")
                );

                if (peso <= 0 || altura <= 0) {
                    JOptionPane.showMessageDialog(this,
                        "Digite valores maiores que zero.");
                    return;
                }

                Pessoa pessoa = new Pessoa(peso, altura);

                CalculadoraIMC calculadora = new CalculadoraIMC();

                double imc = calculadora.calcularIMC(
                    pessoa.peso, pessoa.altura
                );

                int categoria;

                if (imc < 18.5) {
                    categoria = 1;
                } else if (imc < 25) {
                    categoria = 2;
                } else if (imc < 30) {
                    categoria = 3;
                } else {
                    categoria = 4;
                }

                String classificacao;

                switch (categoria) {

                    case 1:
                        classificacao = "Abaixo do peso";
                        break;

                    case 2:
                        classificacao = "Peso normal";
                        break;

                    case 3:
                        classificacao = "Sobrepeso";
                        break;

                    default:
                        classificacao = "Obesidade";
                        break;
                }

                new TelaResultado(imc, classificacao);

            } catch (NumberFormatException erro) {

                JOptionPane.showMessageDialog(this,
                    "Digite valores numéricos válidos.");

            }

        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
