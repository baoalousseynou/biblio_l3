package edu.app.albao.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

public class DataBaseConnexion {
     Connection cnx;
     PreparedStatement pstm;
     ResultSet rs;
     int ok;
    //pour manipuler le fichier db.properties diresctement
     private Properties properties = new Properties();


    public void loadProperties() {

        try (InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream("db.properties")) {

            if (input == null) {
                throw new RuntimeException("Fichier db.properties introuvable !");
            }

            properties.load(input);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }



    public Connection getCnx() {
        return cnx;
    }

    public void setCnx(Connection cnx) {
        this.cnx = cnx;
    }

    public PreparedStatement getPstm() {
        return pstm;
    }

    public void setPstm(PreparedStatement pstm) {
        this.pstm = pstm;
    }

    public ResultSet getRs() {
        return rs;
    }

    public void setRs(ResultSet rs) {
        this.rs = rs;
    }

    public int getOk() {
        return ok;
    }

    public void setOk(int ok) {
        this.ok = ok;
    }


    public void connect(){
        try {
            loadProperties();
            Class.forName("org.postgresql.Driver");
            cnx = DriverManager.getConnection(
                    properties.getProperty("db.url"),
                    properties.getProperty("db.user"),
                    properties.getProperty("db.password")

            );
            System.out.println("connexion success");
        }catch (SQLException e){
            e.printStackTrace();
        }catch (ClassNotFoundException i){
            i.getException();
        }











    }


//    private void connect (){
//        try {
//            Class.forName("org.postgresql.Driver");
//            cnx = DriverManager.getConnection(
//                    Constants.URL,
//                    Constants.USERNAME,
//                    Constants.PASSWORD
//            );
//            System.out.println("Connection reuissi");
//        }catch (SQLException e){
//            e.printStackTrace();
//        }catch (RuntimeException e){
//
//        } catch (ClassNotFoundException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    public void initPrepare(String sql){
//        try {
//            connect();
//            pstm = cnx.prepareStatement(sql);
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }
//    public ResultSet executeSelect(){
//        try {
//            rs = pstm.executeQuery();
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//        return rs;
//    }
//
//    public int executeMaj(){
//        try{
//            ok = pstm.executeUpdate();
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return ok;
//    }
//
//    public void close() {
//        try {
//            if (rs != null) {
//                rs.close();
//            }
//
//            if (pstm != null) {
//                pstm.close();
//            }
//
//            if (cnx != null) {
//                cnx.close();
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }

}
