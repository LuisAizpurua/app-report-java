package com.proyecto;

import java.sql.*;
import java.util.concurrent.atomic.AtomicInteger;

public class RepositoryDB {

    private static RepositoryDB repositoryDB;
    private String url, password,user;
    Connection cn;
    Statement st;
    ResultSet rs;

    public RepositoryDB(String url, String password, String user) {
        this.url = url;
        this.password = password;
        this.user = user;
    }

    private RepositoryDB(){
        this("jdbc:mysql://localhost:3308/datadb","sasa","root");
    }

    public static RepositoryDB builder(){
        if(repositoryDB == null) repositoryDB = new RepositoryDB();
        return repositoryDB;
    }
    public void openConnection(){
        try{
            cn = DriverManager.getConnection(url, user, password);
            st = cn.createStatement();

        }catch(SQLException e){
            System.out.println("Error en la conexion: " + e.getMessage());
        }
    }

    public void closeConnection() {
        try {
            cn.close();
            st.close();
            if(rs != null)  rs.close();
        } catch (SQLException e) {
            System.out.println("Error en la conexion: " + e.getMessage());
        }
    }

    public Connection conexion(){
        if(cn == null) this.openConnection();

        return cn;
    }

    public ResultSet executeQuery(String sql){
        try{
            if(st == null) openConnection();
            this.rs = this.st.executeQuery(sql);
        }catch(SQLException e){
           e.printStackTrace();
        }
        return rs;
    }

    public int executeUpdate(String sql){
        AtomicInteger value = new AtomicInteger();
        try{
            if(st == null) openConnection();

            value.set(st.executeUpdate(sql));
        }catch(SQLException e){
            e.printStackTrace();
        }
        return value.get();
    }
}
