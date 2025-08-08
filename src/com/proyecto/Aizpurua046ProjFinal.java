package com.proyecto;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Aizpurua046ProjFinal implements ActionListener {

    JFrame jFrame;
    Menu menu;

    public Aizpurua046ProjFinal(){
        jFrame = new JFrame("Company");
        jFrame.setBounds(100, 100, 710, 500);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.setLayout(null);
        jFrame.setLocationRelativeTo(null);
        jFrame.setResizable(false);

        menu = new Menu();
        menu.componentes(jFrame);
        jFrame.setVisible(true);


    }

    public static void main(final String[] args){
        new Aizpurua046ProjFinal();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        menu.actionPerformed(e);
    }
}
