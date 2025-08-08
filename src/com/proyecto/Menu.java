package com.proyecto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Menu implements ActionListener {

    JMenu menuStart, menuMaintenance, menuReport;
    JMenuItem itemPresentation, itemExit, itemClient, itemSeller, itemReporteClient, itemReportSeller;
    JMenuBar menuBar;
    JPanel panel;
    JFrame frame;

    public void componentes(JFrame jFrame){

        this.frame = jFrame;

        menuBar = new JMenuBar();
        menuBar.setBounds(1, 1, 1000, 30);

        menuStart = new GenerateComponent("Inicio",5, 0, 45, 30,null).genMenu();

        itemPresentation = new GenerateComponent("Presentacion",5, 0, 15, 15,null).genMenuItemWithListener(this);
        menuStart.add(itemPresentation);

        itemExit = new GenerateComponent("Salir",0, 0, 15, 15,null).genMenuItemWithListener(this);
        menuStart.add(itemExit);

        menuBar.add(menuStart);

        menuMaintenance = new GenerateComponent("Mantenimiento",0, 0, 45, 30,null).genMenu();

        itemClient = new GenerateComponent("Cliente",0, 0, 15, 15,null).genMenuItemWithListener(this);
        menuMaintenance.add(itemClient);

        itemSeller = new GenerateComponent("Vendedor",0, 0, 15, 15,null).genMenuItemWithListener(this);
        menuMaintenance.add(itemSeller);

        menuBar.add(menuMaintenance);

        menuReport = new GenerateComponent("Reporte",0, 0, 45, 30,null).genMenu();

        itemReporteClient = new GenerateComponent("Reporte Cliente",0, 0, 25, 15,null).genMenuItemWithListener(this);
        menuReport.add(itemReporteClient);

        itemReportSeller = new GenerateComponent("Reporte Vendedor",0, 0, 25, 15,null).genMenuItemWithListener(this);
        menuReport.add(itemReportSeller);

        menuBar.add(menuReport);
        jFrame.add(menuBar);
    }

    private void addPanel(JPanel panel){
        if(this.panel != null) this.frame.remove(this.panel);

        this.panel = panel;
        this.frame.add(this.panel,BorderLayout.CENTER);
        this.frame.revalidate();
        this.frame.repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == itemClient) addPanel(new ClientPanel().panel());

        if(e.getSource() == itemSeller) addPanel(new SellerPanel().panel());

        if(e.getSource() == itemExit) System.exit(0);

        if(e.getSource() == itemReporteClient) addPanel(new ReportClient().panel());

        if(e.getSource() == itemReportSeller) addPanel(new ReportSeller().panel());

        if(e.getSource() == itemPresentation) addPanel(new Presentation().panel());
    }
}