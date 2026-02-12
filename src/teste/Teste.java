package teste;

import java.sql.Connection;
import java.sql.DriverManager;

public class Teste {

	 public static void main(String[] args) throws Exception {
	        Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/test", "root", "1234");
	        System.out.println("Conectou!");
	    }

}
