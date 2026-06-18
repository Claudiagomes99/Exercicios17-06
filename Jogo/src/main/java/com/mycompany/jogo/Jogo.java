/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.jogo;

/**
 *
 * @author Cviei
 */
import javax.swing.*;
import java.awt.*;

public class Jogo extends JFrame{
JLabel pergunta;
    JRadioButton pedra, papel, tesoura;
    ButtonGroup grupo;
    JButton jogar;
 
    public Jogo() {
        super("Pedra, Papel ou Tesoura");
        setSize(380, 380);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(44, 62, 80));
 
        pergunta = new JLabel("Pedra, Papel ou Tesoura?");
        pergunta.setBounds(40, 30, 280, 25);
        pergunta.setForeground(Color.WHITE);
        pergunta.setFont(new Font("SansSerif", Font.BOLD, 14));
 
        pedra = criarRadio("Pedra", 40, 80);
        papel = criarRadio("Papel", 40, 120);
        tesoura = criarRadio("Tesoura", 40, 160);
        pedra.setSelected(true);
 
        grupo = new ButtonGroup();
        grupo.add(pedra);
        grupo.add(papel);
        grupo.add(tesoura);
 
        jogar = criarBotao("Jogar", new Color(41, 128, 185));
        jogar.setBounds(100, 210, 180, 35);
 
        jogar.addActionListener(e -> jogarPartida());
 
        add(pergunta);
        add(pedra);
        add(papel);
        add(tesoura);
        add(jogar);
 
        setVisible(true);
    }
 
    private JRadioButton criarRadio(String texto, int x, int y) {
        JRadioButton radio = new JRadioButton(texto);
        radio.setBounds(x, y, 150, 25);
        radio.setForeground(Color.WHITE);
        radio.setOpaque(false);
        return radio;
    }
 
    private JButton criarBotao(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        return btn;
    }
 
    public static int randInt(int min, int max) {
        java.util.Random rand = new java.util.Random();
        return rand.nextInt((max - min) + 1) + min;
    }
 
    private void jogarPartida() {
        int jogadaUsuario;
        if (pedra.isSelected()) {
            jogadaUsuario = 0;
        } else if (papel.isSelected()) {
            jogadaUsuario = 1;
        } else {
            jogadaUsuario = 2;
        }
 
        int jogadaComputador = randInt(0, 2);
 
        String nomeUsuario = nomeJogada(jogadaUsuario);
        String nomeComputador = nomeJogada(jogadaComputador);
        String vencedor;
 
        if (jogadaUsuario == jogadaComputador) {
            vencedor = "Empate!";
        } else if ((jogadaUsuario == 0 && jogadaComputador == 2) ||
                   (jogadaUsuario == 1 && jogadaComputador == 0) ||
                   (jogadaUsuario == 2 && jogadaComputador == 1)) {
            vencedor = "Vencedor: Usuario!";
        } else {
            vencedor = "Vencedor: Computador!";
        }
 
        String texto = "<html><center>Voce: " + nomeUsuario + " | Pc: " + nomeComputador
                + "<br>" + vencedor + "</center></html>";
 
        abrirJanelaResultado(texto);
    }
 
    private void abrirJanelaResultado(String texto) {
        JFrame janelaResultado = new JFrame("Resultado");
        janelaResultado.setSize(300, 170);
        janelaResultado.setLocationRelativeTo(this);
        janelaResultado.setLayout(null);
        janelaResultado.getContentPane().setBackground(new Color(44, 62, 80));
 
        JLabel lResultado = new JLabel(texto, SwingConstants.CENTER);
        lResultado.setBounds(20, 15, 260, 70);
        lResultado.setForeground(Color.WHITE);
        lResultado.setBorder(BorderFactory.createLineBorder(Color.WHITE));
 
        JButton fechar = criarBotao("OK", new Color(192, 57, 43));
        fechar.setBounds(100, 95, 100, 30);
        fechar.addActionListener(e -> janelaResultado.dispose());
 
        janelaResultado.add(lResultado);
        janelaResultado.add(fechar);
 
        janelaResultado.setVisible(true);
    }
 
    private String nomeJogada(int jogada) {
        switch (jogada) {
            case 0: return "Pedra";
            case 1: return "Papel";
            default: return "Tesoura";
        }
    }
 
    
}
