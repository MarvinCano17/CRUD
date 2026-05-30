package main.empleadosDAL;

import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static String User = "root";
    private static String Password = "123456789";
    private static String Url = "jdbc:mysql://localhost:3306/CRUD";
    public Connection getConnection(){
        Connection conx = null;
        try {
            conx = (Connection)DriverManager.getConnection(Url, User, Password);
            System.out.println("Conexion establecida");
        } catch (Exception e) {
            System.out.println("Error en la conexion");
        }
        return conx;
    }
    
    public int ejecutarSentenciaSQL(String strSentenciaSQL){
        Connection conx = getConnection();
        
        try {
            PreparedStatement pstm = conx.prepareStatement(strSentenciaSQL);
            pstm.execute();
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public ResultSet consultarRegistros(String strSentenciaSQL){
        Connection conx = getConnection();
        
        try {
            PreparedStatement pstm = conx.prepareStatement(strSentenciaSQL);
            ResultSet respuesta = pstm.executeQuery();
            return respuesta;
            
        } catch (Exception e) {
            System.out.println(e);
            return null;
        }
    }
}
