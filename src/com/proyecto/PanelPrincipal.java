package com.proyecto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class PanelPrincipal {

    protected OperationDB operationDB;
    protected DefaultTableModel model;
    protected  JTable tableData;

    protected JComboBox<DepartmentProvince> comboBox;

    protected JPanel panel;

    protected JButton buttonClear, buttonSearch, buttonAdding, buttonUpdate, buttonDelete, buttonList;

    public PanelPrincipal(){
        this.operationDB = OperationDB.builder();

        panel = new GenerateComponent("",0, 25, 700, 470,null).genPanel(Color.lightGray);

        tableData = new JTable();
        tableData.setBounds(20, 10, 530, 220);
        panel.add(tableData);

        comboBox = new JComboBox<>();
        comboBox.setBounds(220, 345, 200, 25);
        panel.add(comboBox);
    }


    protected void generateButton(ActionListener listener){
        buttonClear = (JButton) new GenerateComponent("Limpiar",570, 95, 100, 40,panel).genButtonWithActionListener(listener,false);
        buttonSearch = (JButton) new GenerateComponent("Buscar",570, 140, 100, 40, panel).genButtonWithActionListener(listener, false);
        buttonAdding = (JButton) new GenerateComponent("Adicionar",570, 185, 100, 40, panel).genButtonWithActionListener(listener, false);
        buttonUpdate = (JButton) new GenerateComponent("Modificar",570, 230, 100, 40, panel).genButtonWithActionListener(listener,false);
        buttonDelete = (JButton)  new GenerateComponent("Eliminar",570, 275, 100, 40, panel).genButtonWithActionListener(listener,false);
        buttonList = (JButton) new GenerateComponent("Listar",570, 320, 100, 40, panel).genButtonWithActionListener(listener,false);

    }

    public JPanel panel(){
        panel.setVisible(true);
        return panel;
    }

    private PanelPrincipal typeClassHerency(TClass tClass){
        return switch (tClass){
            case CLIENT -> ClientPanel.getClientPanel();
            case SELLER -> SellerPanel.getSellerPanel();
        };
    }
    protected void loadComboBox(String nameTable, JComboBox<DepartmentProvince> comboBox){

        try {
            comboBox.removeAllItems();

            String sql = String.format("SELECT ID, CODIGO, DESCRIPCION FROM %s", nameTable);
            List<Map<String, Object>> listData = operationDB.findAll(sql);
            for (Map<String, Object> row : listData) {
//                System.out.printf("%s - %s | %s \n",row.get("ID"),row.get("CODIGO"), row.get("DESCRIPCION"));
                comboBox.addItem(new DepartmentProvince((Integer) row.get("ID"),(String) row.get("CODIGO"),(String) row.get("DESCRIPCION")));
            }
            listData.clear();
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }

    public boolean searchData(String query, TClass tClass) {
        try {
            Map<String,Object> mapData = this.operationDB.search(query);
            buttonSearch.setEnabled(false);

            if(mapData.isEmpty()){
                buttonDelete.setEnabled(false);
                buttonUpdate.setEnabled(false);
                return false;
            }

            buttonAdding.setEnabled(false);
            buttonDelete.setEnabled(true);
            buttonUpdate.setEnabled(true);
            addTextEachComp(mapData, typeClassHerency(tClass));
            return true;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    protected void addTextEachComp(Map<String,Object> mapData, PanelPrincipal panel){
        Arrays.stream(panel.getClass().getDeclaredFields())
                .filter(field -> JTextField.class.isAssignableFrom(field.getType()))
                .forEach(field -> {
                    try {
                        field.setAccessible(true);
                        JTextField textField = (JTextField) field.get(panel);
                        Object obj = mapData.getOrDefault(textField.getName().toUpperCase(),"");
                        textField.setText(String.valueOf(obj));
                 } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }
                });
    }

    protected void insertData(String query) {
        Boolean isInserted = operationDB.updateData(query);
        if(isInserted){clearButton();}
    }

    protected void updateData(String query) {
        boolean response = operationDB.updateData(query);
        if (!response) {
            JOptionPane.showMessageDialog(null, "Complete los campos");
        }else {
            clearButton();
        }
    }

    protected void deleteData(String query) {
        Boolean isDeleted = operationDB.delete(query);
        if(isDeleted){
            clearButton();
        }
    }

    protected void listData(Object[] columnsTitle, String query) {
        model = new DefaultTableModel();

        Arrays.stream(columnsTitle).forEach(model::addColumn);
        model.addRow(columnsTitle);

       List<Map<String,Object>> listData = operationDB.findAll(query);
        for (Map<String, Object> row : listData) {
//            System.out.println(Arrays.toString(row.values().toArray()));
            model.addRow(row.values().toArray());
        }
        tableData.setModel(model);
        listData.clear();
    }

    protected enum TClass{
        SELLER("seller"), CLIENT("client");
        TClass(String seller) {}
    }

    protected record QueryEvent(String querySearch, String queryAdding, String queryUpdate, String queryDelete){}
    public void actionPerformedPrincipal(ActionEvent e, QueryEvent query){

//        if(e.getSource() == buttonSearch) { this.searchData(query.querySearch, TClass.CLIENT);}

        if(e.getSource() == buttonAdding) {this.insertData(query.queryAdding);}

        if(e.getSource() == buttonUpdate) {this.updateData(query.queryUpdate);}

        if(e.getSource() == buttonDelete) {this.deleteData(query.queryDelete);}
    }

    protected void clearButton(){
        buttonSearch.setEnabled(true);
        buttonDelete.setEnabled(false);
        buttonAdding.setEnabled(true);
        buttonUpdate.setEnabled(false);
    }
}