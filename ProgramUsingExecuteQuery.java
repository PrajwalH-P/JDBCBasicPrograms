package com.rc.statement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ProgramUsingExecuteQuery {
	public static void main(String[] args) {
		try {
			Connection conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521/orcl","scott","tiger");
			Statement st = conn.createStatement();
			ResultSet res = st.executeQuery("select * from dept");
			while(res.next()) {
				System.out.println(res.getInt(1)+"/"+res.getString(2)+"/"+res.getString(3));
			}
			res.close();
			st.close();
			conn.close();
			System.out.println("End");
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}
	}
}
