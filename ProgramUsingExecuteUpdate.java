package com.rc.statement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ProgramUsingExecuteUpdate {
	public static void main(String[] args) {
		try {
			Connection conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521/orcl","scott","tiger");
			Statement st =conn.createStatement();
			int resultSet = st.executeUpdate("Insert into dept values (5,'Business','New Jersey')");
			System.out.println("The number of rows affected "+resultSet);
			st.close();
			conn.close();
		}catch(SQLException e) {
			e.printStackTrace();
			
		}
	}
}
