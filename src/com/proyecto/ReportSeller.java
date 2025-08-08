package com.proyecto;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReportSeller extends Report implements ActionListener {
    private final static String[] options = new String[]{"apellido","codigo","departamento"};
    public ReportSeller() {
        super("Reporte De Vendedor", options, "report_seller");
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