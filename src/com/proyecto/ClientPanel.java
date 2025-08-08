package com.proyecto;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ClientPanel extends PanelPrincipal implements ActionListener {

    Client client;
    public static ClientPanel clientPanel;

    JTextField tf_nombre, tf_apellido, tf_cedula, tf_direccion, tf_telefono,tf_compraAnual;

    public ClientPanel(){
        super();
        clientPanel = this;
        client = Client.builder();

        generateButton(this);

        tf_cedula = new GenerateComponent("cedula",280,245,100,25, panel).genTextField();
        tf_nombre = new GenerateComponent("nombre",95,245,100,25, panel).genTextField();
        tf_apellido = new GenerateComponent("apellido",95,275,100,25, panel).genTextField();
        tf_direccion = new GenerateComponent("direccion",280,275,100,25, panel).genTextField();
        tf_telefono = new GenerateComponent("telefono",95,310,100,25, panel).genTextField();
        tf_compraAnual = new GenerateComponent("compra_anual",95,345,100,25, panel).genTextField();


        new GenerateComponent("Cedula", 220, 245, 90, 25,panel).genLabel();
        new GenerateComponent("Nombre", 35, 245, 90, 25,panel).genLabel();
        new GenerateComponent("Apellido",35,275,90,25,panel).genLabel();
        new GenerateComponent("Direccion", 220, 275, 90, 25,panel).genLabel();
        new GenerateComponent("Telefono", 30, 310, 90, 25,panel).genLabel();
        new GenerateComponent("Compra Anual", 30, 345, 90, 25,panel).genLabel();
        new GenerateComponent("Provincia", 220, 320, 90, 25,panel).genLabel();

        loadComboBox("provincia", comboBox);

        enabledTextField(false,true);
        clear();
    }

    protected static ClientPanel getClientPanel(){
        if(clientPanel == null) clientPanel = new ClientPanel();
        return clientPanel;
    }

    @Override
    public void actionPerformed(ActionEvent e){
        String id = tf_cedula.getText();
        String name = tf_nombre.getText();
        String lastName = tf_apellido.getText();
        String address = tf_direccion.getText();
        String phone = tf_telefono.getText();
        String buyAnual = tf_compraAnual.getText();

        DepartmentProvince departmentProvince = (DepartmentProvince) comboBox.getSelectedItem();

        if(departmentProvince == null) return;

        QueryEvent queryEvent = new QueryEvent(
                String.format("select cedula, nombre, apellido, telefono, direccion,compra_anual from client where cedula = '%s'", id),
                String.format("insert into client(cedula,nombre,apellido,direccion,telefono,id_provincia,compra_anual) values ('%s','%s','%s','%s','%s',%d,'%s')", id, name, lastName, address, phone, departmentProvince.getId(), 0.0),
                String.format("update client set nombre = '%s', apellido = '%s', direccion = '%s', telefono = '%s',compra_anual= '%s' where cedula = '%s'",name,lastName, address, phone, buyAnual,id),
                String.format("delete from client where cedula = '%s'", id)
        );

        actionPerformedPrincipal(e,queryEvent);
        if(e.getSource() == buttonList){
            Object[] columnsTitle = {"CEDULA", "NOMBRE", "APELLIDO", "TELEFONO", "PROVINCIA"};
            String query = "select c.cedula, c.nombre, c.apellido, c.telefono, p.descripcion from client c inner join provincia p on p.id = c.id_provincia";
            this.listData(columnsTitle, query);
        }

        if(e.getSource() == buttonSearch){
            boolean isEnabled = this.searchData(queryEvent.querySearch(), TClass.CLIENT);
            enabledTextField(true,!isEnabled);
        }

        if(e.getSource() == buttonClear){
            enabledTextField(false,true);
            clearButton();
            clear();
        }
    }

    public void clear(){
        tf_cedula.setText("");
        tf_nombre.setText("");
        tf_apellido.setText("");
        tf_direccion.setText("");
        tf_telefono.setText("");
        tf_compraAnual.setText("");
    }

    public void enabledTextField(boolean enabled, boolean enableCedula){
        tf_cedula.setEnabled(enableCedula);
        tf_nombre.setEnabled(enabled);
        tf_apellido.setEnabled(enabled);
        tf_direccion.setEnabled(enabled);
        tf_telefono.setEnabled(enabled);
        tf_compraAnual.setEnabled(enabled);
    }
}