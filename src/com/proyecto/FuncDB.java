package com.proyecto;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

public interface FuncDB {

    default  Map<String, Object> iteratorByColumn(ResultSet rs){
        try {
            ResultSetMetaData rsmeta = rs.getMetaData();
            int columnCount =  rsmeta.getColumnCount();

            Map<String, Object> map = new LinkedHashMap<>();
            for(int i = 1; i <= columnCount; i++){
                String key = rsmeta.getColumnName(i);
                Object value = rs.getObject(i);
                map.put(key,value);
        }
            return map;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
