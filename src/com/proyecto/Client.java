package com.proyecto;

import java.util.List;

public class Client extends Person implements IteratorFields {

    private int id;
    private String direccion;
    private String cedula;
    private String telefono;
    private Double compraAnual;

    private DepartmentProvince provincia;

    private static Client client;
    private Client(){}

    public static Client builder(){
        if(client == null)  client = new Client();
        return client;
    }

    public void setData(String nombre,String apellido,String direccion,String cedula,String telefono,Double compraAnual){
        this.id = 0;
        this.nombre = nombre;
        this.apellido = apellido;
        this.direccion = direccion;
        this.cedula = cedula;
        this.telefono = telefono;
        this.compraAnual = compraAnual;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Double getCompraAnual() {
        return compraAnual;
    }

    public void setCompraAnual(Double compraAnual) {
        this.compraAnual = compraAnual;
    }

    public DepartmentProvince getProvincia() {
        return provincia;
    }

    public void setProvincia(DepartmentProvince provincia) {
        this.provincia = provincia;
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
