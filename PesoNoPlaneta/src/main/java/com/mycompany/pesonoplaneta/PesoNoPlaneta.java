/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pesonoplaneta;

/**
 *
 * @author Cviei
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
 
public class PesoNoPlaneta extends JFrame{
 JLabel lPeso;
    JTextField tPeso;
    JButton calcular;
    JRadioButton mercurio, venus, marte, jupiter, saturno, urano;
    ButtonGroup grupo;
 
    public PesoNoPlaneta() {
        super("Calculadora de Peso nos Planetas");
        setSize(420, 420);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(34, 70, 110));
 
        lPeso = new JLabel("Peso na Terra (kg):");
        lPeso.setBounds(40, 30, 150, 25);
        lPeso.setForeground(Color.WHITE);
 
        tPeso = criarCampo(200, 30);
 
        mercurio = criarRadio("Mercurio", 40, 80);
        venus = criarRadio("Venus", 220, 80);
        marte = criarRadio("Marte", 40, 120);
        jupiter = criarRadio("Jupiter", 220, 120);
        saturno = criarRadio("Saturno", 40, 160);
        urano = criarRadio("Urano", 220, 160);
        mercurio.setSelected(true);
 
        grupo = new ButtonGroup();
        grupo.add(mercurio);
        grupo.add(venus);
        grupo.add(marte);
        grupo.add(jupiter);
        grupo.add(saturno);
        grupo.add(urano);
 
        calcular = criarBotao("Calcular Peso", new Color(39, 174, 96));
        calcular.setBounds(110, 220, 200, 35);
 
        calcular.addActionListener(e -> calcularPeso());
 
        add(lPeso);
        add(tPeso);
        add(mercurio);
        add(venus);
        add(marte);
        add(jupiter);
        add(saturno);
        add(urano);
        add(calcular);
 
        setVisible(true);
    }
 
    private JTextField criarCampo(int x, int y) {
        JTextField campo = new JTextField();
        campo.setBounds(x, y, 150, 30);
        return campo;
    }
 
    private JButton criarBotao(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        return btn;
    }
 
    private JRadioButton criarRadio(String texto, int x, int y) {
        JRadioButton radio = new JRadioButton(texto);
        radio.setBounds(x, y, 150, 25);
        radio.setForeground(Color.WHITE);
        radio.setOpaque(false);
        return radio;
    }
 
    private void calcularPeso() {
        try {
            double pesoTerra = Double.parseDouble(tPeso.getText());
 
            double gravidade;
            String nomePlaneta;
 
            if (mercurio.isSelected()) {
                gravidade = 0.37;
                nomePlaneta = "Mercurio";
            } else if (venus.isSelected()) {
                gravidade = 0.88;
                nomePlaneta = "Venus";
            } else if (marte.isSelected()) {
                gravidade = 0.38;
                nomePlaneta = "Marte";
            } else if (jupiter.isSelected()) {
                gravidade = 2.64;
                nomePlaneta = "Jupiter";
            } else if (saturno.isSelected()) {
                gravidade = 1.15;
                nomePlaneta = "Saturno";
            } else {
                gravidade = 1.17;
                nomePlaneta = "Urano";
            }
 
            double pesoPlaneta = (pesoTerra / 10) * gravidade;
            String texto = "Seu peso em " + nomePlaneta + ": " + String.format("%.1f", pesoPlaneta) + " kg";
 
            abrirJanelaResultado(texto);
 
        } catch (Exception e) {
            abrirJanelaResultado("Digite um peso valido!");
        }
    }
 
    private void abrirJanelaResultado(String texto) {
        JFrame janelaResultado = new JFrame("Resultado");
        janelaResultado.setSize(300, 150);
        janelaResultado.setLocationRelativeTo(this);
        janelaResultado.setLayout(null);
        janelaResultado.getContentPane().setBackground(new Color(34, 70, 110));
        
        Icon icone = UIManager.getIcon("OptionPane.informationIcon");
 
        JLabel lResultado = new JLabel(texto, SwingConstants.CENTER);
        lResultado.setBounds(20, 20, 260, 50);
        lResultado.setForeground(Color.WHITE);
        lResultado.setBorder(BorderFactory.createLineBorder(Color.WHITE));
 
        JButton fechar = criarBotao("OK", new Color(192, 57, 43));
        fechar.setBounds(100, 80, 100, 30);
        fechar.addActionListener(e -> janelaResultado.dispose());
 
        janelaResultado.add(lResultado);
        janelaResultado.add(fechar);
 
        janelaResultado.setVisible(true);
    }
 
    
}
 