package com.example.util;

import oracle.jdbc.OracleConnection;
import oracle.jdbc.datasource.impl.OracleDataSource;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBUtil {

    public static Connection getConnection_new() throws SQLException{


        var oracleDataSource=new OracleDataSource();
        oracleDataSource.setUser("c##scott");
        oracleDataSource.setPassword("tiger");
        oracleDataSource.setURL("jdbc:oracle:thin:@localhost:1521:XE");
        return oracleDataSource.getConnection();
    }
    //Null Handling
    public static String handleNull(String value){
        return value==null?"N/A":value;
    }
}
