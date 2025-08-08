package com.proyecto;

import java.util.List;

public class Seller extends Person implements IteratorFields{

    private int id;
    private String codigo;

    private String cargo;
    private Double ventaMensual;
    private Double ventaAnual;

    private DepartmentProvince departamento;


    private static Seller seller;

    private Seller(){}

    public static Seller builder(){
        if(seller == null)  seller = new Seller();
        return seller;
    }

    public void setData(String codigo, String nombre,String apellido, String cargo,Double ventaAnual,Double ventaMensual){
        this.id = 0;
        this.codigo = codigo;
        this.cargo = cargo;
        this.ventaAnual = ventaAnual;
        this.nombre = nombre;
        this.apellido = apellido;
        this.ventaMensual = ventaMensual;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }


    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public Double getVentaMensual() {
        return ventaMensual;
    }

    public void setVentaMensual(Double ventaMensual) {
        this.ventaMensual = ventaMensual;
    }

    public Double getVentaAnual() {
        return ventaAnual;
    }

    public void setVentaAnual(Double ventaAnual) {
        this.ventaAnual = ventaAnual;
    }
    public DepartmentProvince getDepartamento() {
        return departamento;
    }

    public void setDepartamento(DepartmentProvince departamento) {
        this.departamento = departamento;
    }

    @Override
    public List<String> listFields() {
        Client clientClone = null;
        try {
            clientClone = (Client) this.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
        return this.streamFields(clientClone);
    }
}
