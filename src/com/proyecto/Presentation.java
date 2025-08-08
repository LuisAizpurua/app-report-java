package com.proyecto;

import javax.swing.*;
import java.awt.*;

public class Presentation {

    JLabel label;
    JPanel panel;

    public Presentation(){
        this("Eduardo Marmolejo","8-972-1638");
    }
    public Presentation(String name, String cedula){
        panel = new JPanel();
        panel.setBounds(0, 25, 700, 440);
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);

        label("Universidad Tecnológica de Panamá",100, 50, 500, 35,30);
        label("Facultad De Sistema Computacional",135, 90, 500, 35,26);
        label("Desarrollo Y Gestion De Software",150, 130, 500, 35,25);
        label("Ricardo Chan",245, 170, 500, 30,25);
        label(name,235, 210, 500, 30,25);
        label(cedula,265, 245, 500, 35,25);
        label("Fecha: 02-08-2025",240, 290, 500, 25,25);
    }

    public final void label(String text,int x,int y,int width,int height,int size){
        label = new GenerateComponent(text,x,y,width,height, this.panel)
                .genLabelWithFont(new Font("Times New Roman",Font.BOLD,size));
        label.setForeground(Color.white);
    }
    public JPanel panel(){return panel;}
}
