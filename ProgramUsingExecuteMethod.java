package com.rc.statement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ProgramUsingExecuteMethod {
	public static void main(String[] args) {
		Connection con = null;
		Statement st = null;
		boolean rs = false;
		try {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521/orcl","scott","tiger");
		st = con.createStatement();
		rs = st.execute("select * from emp");
		
		}catch(ClassNotFoundException |SQLException e) {
			e.printStackTrace();
			
		}
		finally {
			try { 
			st.close();
			con.close();
			}catch(NullPointerException |SQLException e1) {
				System.out.println(e1.getMessage());
			}
		}
		System.out.println("The result is"+rs);
	}

}
