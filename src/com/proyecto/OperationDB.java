package com.proyecto;

import javax.swing.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class OperationDB implements FuncDB{

    private static OperationDB operationDB;
    private RepositoryDB repositoryDB;
    private final List<Map<String,Object>> listData = new LinkedList<>();

    private OperationDB(){
        this.repositoryDB = RepositoryDB.builder();
    }

    public static OperationDB builder(){
        if(operationDB == null) operationDB = new OperationDB();
        return operationDB;
    }


    public Map<String, Object> search(String query){
        try(ResultSet rs = repositoryDB.executeQuery(query)){
            if(rs.next()){
                return this.iteratorByColumn(rs);
            }
            return Collections.emptyMap();
        }catch (SQLException exception){
            throw new RuntimeException(exception.getMessage());
        }
    }

    public List<Map<String,Object>> findAll(String sql){
        try(ResultSet rs = repositoryDB.executeQuery(sql)){
            while(rs.next()){
               listData.add(this.iteratorByColumn(rs));
            }
            return listData;
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }



    public Boolean delete(String query){
        int responseNum = repositoryDB.executeUpdate(query);
        return responseNum != 0;
    }

    public Boolean updateData(String query) {
        int responseNum = repositoryDB.executeUpdate(query);
        if (responseNum == 0) {
            JOptionPane.showMessageDialog(null, "Complete los campos");
            return false;
        }
        return true;
    }
}
