package com.proyecto;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SellerPanel extends PanelPrincipal implements ActionListener {

    Seller seller;
    public static SellerPanel sellerPanel;
    JTextField tf_nombre, tf_apellido,tf_codigo, tf_cargo, tf_ventaMensual, tf_ventaAnual;

    public SellerPanel() {
        super();
        sellerPanel = this;
        seller = Seller.builder();

        generateButton(this);

        tf_codigo = new GenerateComponent("codigo",280,245,100,25, panel).genTextField();
        tf_nombre = new GenerateComponent("nombre",110,245,100,25, panel).genTextField();
        tf_apellido = new GenerateComponent("apellido",280,275,100,25, panel).genTextField();
        tf_cargo = new GenerateComponent("cargo",280,305,100,25, panel).genTextField();
        tf_ventaMensual = new GenerateComponent("venta_mensual",110, 275, 70, 25, panel).genTextField();
        tf_ventaAnual = new GenerateComponent("venta_anual",110, 305, 70, 25, panel).genTextField();

        new GenerateComponent("Codigo", 225, 245, 90, 25, panel).genLabel();
        new GenerateComponent("Nombre", 35, 245, 90, 25, panel).genLabel();
        new GenerateComponent("Apellido", 225, 275, 90, 25, panel).genLabel();
        new GenerateComponent("Cargo", 225, 305, 90, 25, panel).genLabel();
        new GenerateComponent("Venta Mensual", 20, 275, 90, 25, panel).genLabel();
        new GenerateComponent("Venta Anual", 20, 305, 90, 25, panel).genLabel();
        new GenerateComponent("Departamento", 130, 345, 90, 25,panel).genLabel();

        loadComboBox("departamento", comboBox);
        enabledTextField(false, true);
        clear();
    }

    public static SellerPanel getSellerPanel() {
        if(sellerPanel == null) sellerPanel = new SellerPanel();
        return sellerPanel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String code = tf_codigo.getText();
        String name = tf_nombre.getText();
        String lastName = tf_apellido.getText();
        String charges = tf_cargo.getText();
        String monthySale = tf_ventaMensual.getText();
        String annualSale = tf_ventaAnual.getText();

        DepartmentProvince departmentProvince = (DepartmentProvince) comboBox.getSelectedItem();
        if(departmentProvince == null) return;

        QueryEvent queryEvent = new QueryEvent(
                String.format("select codigo, nombre, apellido, cargo, venta_mensual, venta_anual from vendedor where codigo = '%s'", code),
                String.format("insert into vendedor(codigo, nombre, apellido, id_departamento, cargo, venta_mensual, venta_anual) values ('%s','%s','%s',%d,'%s','%s','%s')", code,name,lastName,departmentProvince.getId(),charges, monthySale, annualSale),
                String.format("update vendedor set nombre = '%s', apellido = '%s', cargo = '%s', venta_mensual = '%s', venta_anual = '%s' where codigo = '%s'", name, lastName, charges, monthySale,annualSale, code),
                String.format("delete from vendedor where codigo = '%s'", code)
        );

        actionPerformedPrincipal(e,queryEvent);

        if (e.getSource() == buttonList){
            Object[] columnsTitle = {"CODIGO", "NOMBRE", "APELLIDO", "DEPARTAMENTO", "CARGO"};
            String query = "select v.codigo, v.nombre, v.apellido, d.descripcion, v.cargo from vendedor v inner join departamento d on d.id = v.id_departamento";
            this.listData(columnsTitle, query);
        }

        if(e.getSource() == buttonSearch){
            boolean isEnabled = this.searchData(queryEvent.querySearch(), TClass.SELLER);
            enabledTextField(true,!isEnabled);
        }


        if(e.getSource() == buttonClear){
            clearButton();
            enabledTextField(false, true);
            clear();
        }
    }

    public void clear(){
        tf_codigo.setText("");
        tf_nombre.setText("");
        tf_apellido.setText("");
        tf_cargo.setText("");
        tf_ventaMensual.setText("");
        tf_ventaAnual.setText("");
    }

    public void enabledTextField(boolean enabled, boolean enableCode){
        tf_codigo.setEnabled(enableCode);
        tf_nombre.setEnabled(enabled);
        tf_apellido.setEnabled(enabled);
        tf_cargo.setEnabled(enabled);
        tf_ventaMensual.setEnabled(enabled);
        tf_ventaAnual.setEnabled(enabled);
    }
}