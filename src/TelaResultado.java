
import javax.swing.*;
import java.awt.*;

public class TelaResultado extends JFrame {

    public TelaResultado(double imc, String classificacao) {

        setTitle("Resultado do IMC");
        setSize(300, 180);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3, 1, 5, 5));

        JLabel titulo = new JLabel("Resultado do IMC", SwingConstants.CENTER);
        JLabel valor = new JLabel("Seu IMC: " + String.format("%.2f", imc), SwingConstants.CENTER);
        JLabel resultado = new JLabel(classificacao, SwingConstants.CENTER);

        add(titulo);
        add(valor);
        add(resultado);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
