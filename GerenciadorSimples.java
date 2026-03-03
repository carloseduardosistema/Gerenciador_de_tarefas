import javax.swing.*;
import java.awt.*;

public class GerenciadorSimples {

    public static void main(String[] args) {

        JFrame janela = new JFrame("Lista de Tarefas");
        janela.setSize(450 , 350);
        janela.setLayout(null);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.getContentPane().setBackground(new Color(30, 30, 30));
        janela.setLayout(null);

        JLabel titulo = new JLabel("MINHAS TAREFAS");
        titulo.setBounds(130, 10, 200, 30);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        janela.add(titulo);

        JTextField campo = new JTextField();
        campo.setBounds(30 , 60 , 270 , 35);
        campo.setFont(new Font("Arial", Font.PLAIN, 14));
        janela.add(campo);

        JButton botao = new JButton("Adicionar");
        botao.setBounds(310, 60, 100, 35);
        botao.setBackground(new Color(0, 120, 215));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        janela.add(botao);

       
        JTextArea area = new JTextArea();
        area.setBounds(30, 110, 380, 170);
        area.setBackground(new Color(45, 45, 45));
        area.setForeground(Color.WHITE);
        area.setFont(new Font("Arial", Font.PLAIN, 14));
        area.setEditable(false);

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBounds(30, 110, 380, 170);
        janela.add(scroll);

         botao.addActionListener(e -> {
            String texto = campo.getText();
            if (!texto.isEmpty()) {
                area.append("• " + texto + "\n");
                campo.setText("");
            }
        });

        janela.setVisible(true);
    }
}