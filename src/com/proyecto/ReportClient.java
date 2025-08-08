package com.proyecto;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReportClient extends Report implements ActionListener{
    private final static String[] options = new String[]{"apellido","cedula","monto de compra"};

    public ReportClient(){
        super("Reporte De Cliente", options,"report_client");
        attachListeners();
    }

    private void attachListeners() {
        buttonReport.addActionListener(this);
        rb1.addActionListener(this);
        rb2.addActionListener(this);
        rb3.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == buttonReport) generateReport(radioSelected());
    }
}