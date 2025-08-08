package com.proyecto;

import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class Report {

    protected JPanel panel;
    protected JLabel label;
    protected JRadioButton rb1, rb2, rb3;
    protected JButton buttonReport;
    protected ButtonGroup orderRadio;
    protected final Map<String,Object> param = new HashMap<>();
    protected String nameReport;

    public Report(String title, String[] nameOptions, String nameReport){
        this.nameReport = nameReport;

        panel = new GenerateComponent("",0, 25, 700, 470,null).genPanel(Color.lightGray);

        label = new GenerateComponent(title, 220, 65, 350, 25, panel).genLabelWithFont(new Font("Times New Roman",Font.BOLD,25));

        buttonReport = (JButton) new GenerateComponent("Generar Reporte",270, 100, 150, 40,panel).genButtonWithActionListener(null,false);

        rb1 = (JRadioButton) new GenerateComponent(nameOptions[0],370, 190, 20, 20, panel).genButtonWithActionListener(null,true);
        rb2 =(JRadioButton) new GenerateComponent(nameOptions[1],370, 230, 20, 20, panel).genButtonWithActionListener(null,true);
        rb3 = (JRadioButton) new GenerateComponent(nameOptions[2],370, 270, 20, 20, panel).genButtonWithActionListener(null, true);

        orderRadio = new ButtonGroup();
        Stream.of(rb1, rb2, rb3).forEach(orderRadio::add);

        new GenerateComponent("ELIGE UN ORDEN:",290, 160, 170, 25,panel).genLabel();
        new GenerateComponent(rb1.getName(),260, 190, 70, 25,panel).genLabel();
        new GenerateComponent(rb2.getName(),260, 230, 70, 25, panel).genLabel();
        new GenerateComponent(rb3.getName(),260, 270, 130, 25, panel).genLabel();

    }

    public JPanel panel(){
        return panel;
    }

    public void generateReport(String order)
    {
        try
        {
            RepositoryDB bd = RepositoryDB.builder();
            bd.openConnection();

            if(order.equals("monto de compra")) param.put("orden","compra_anual");
            else param.put("orden",order);

            JasperPrint jasperPrint = JasperFillManager.fillReport(nameReport.concat(".jasper"),param, bd.conexion());
            JasperViewer jasperViewer = new JasperViewer(jasperPrint,false);
            jasperViewer.setVisible(true);

            param.clear();
            bd.closeConnection();
        } catch(Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public String radioSelected(){
        return Arrays.stream(this.getClass().getSuperclass().getDeclaredFields())
                .filter(field-> JRadioButton.class.isAssignableFrom(field.getType()))
                .map(field -> {
                    try {
                        field.setAccessible(true);
                        return (JRadioButton) field.get(this);
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }
                })
                .filter(JRadioButton::isSelected)
                .findFirst()
                .map(JRadioButton::getName).orElse(null);
    }
}