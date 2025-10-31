package contador;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class ContadorEnBDsoloUpdateSql {

	public static void main(String[] args) {
		final String claveContador = "contador1";
		// La actualización en el propio SQL sí es atómica:
		final String sqlActualización = "UPDATE contadores SET cuenta=cuenta+1 WHERE nombre='" + claveContador + "';";
	
		File fich= new File("ruta.ini");
		final String creaTabla= "CREATE TABLE IF NOT EXISTS contadores (nombre varchar(10) primary key, cuenta int);";
		final String insertaValores= "INSERT INTO contadores VALUES ('contador1',0);";
		
		 try(BufferedReader br= new BufferedReader(new FileReader(fich.getAbsolutePath()))){
			 //Class.forName("org.mariadb.jdbc.Driver");  
			 Properties prop= new Properties();
			 prop.load(br);
			 Connection connection = DriverManager.getConnection(prop.getProperty("ruta"));  
			 PreparedStatement crea= connection.prepareStatement(creaTabla);
			 crea.execute();
			 PreparedStatement inserta= connection.prepareStatement(insertaValores);
			 //inserta.execute();
			 
			 PreparedStatement actualización = connection.prepareStatement(sqlActualización);
			 for (int i=0; i<1000;i++) {
				 if (actualización.executeUpdate() != 1) break;
				//if (i%10==0) System.out.println(i/10 + "%");
			 }
			 
			 
		 } // try
		 catch (SQLException e) {
			 System.out.println(e.getMessage());
		 }
		 catch (Exception e) {
			 e.printStackTrace();
		 }
	} // main

} // class
