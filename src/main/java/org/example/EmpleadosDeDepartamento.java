package org.example;

import java.sql.*;
import java.util.Scanner;

public class EmpleadosDeDepartamento {
    public static void main(String[] args) {
        try(Connection conn = DriverManager.getConnection(
                DBConfig.getUrl(),
                DBConfig.getUser(),
                DBConfig.getPassword());
            Statement stmt =conn.createStatement()){
            Scanner sc = new Scanner(System.in);
            System.out.println("Introduzca el id de departamento: ");
            String idDep = sc.nextLine();

            String sql = "SELECT id_empleado, nombre, salario " +
                            "FROM EMPLEADO " +
                            "WHERE DEPARTAMENTO_ID = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, idDep);

            ResultSet rs = pstmt.executeQuery();
            while(rs.next()){
                String id = rs.getString("ID_EMPLEADO");
                String nombre = rs.getString("NOMBRE");
                int salario = rs.getInt("SALARIO");
                System.out.println(id + " " + nombre + " " + salario + " " + idDep);
            }



        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}