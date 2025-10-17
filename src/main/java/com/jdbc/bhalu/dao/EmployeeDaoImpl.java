package com.jdbc.bhalu.dao;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.*;

import com.jdbc.bhalu.entity.Employee;

public class EmployeeDaoImpl implements EmployeeDao{

	public static Connection connection;
	static {
		try {
			connection= DriverManager.getConnection("jdbc:mysql://127.0.0.1:/bhalu","root","r@jput47");
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void saveEmployee(Employee e) throws SQLException {
		// TODO Auto-generated method stub
		Statement statement= connection.createStatement();
		statement.executeUpdate("insert into Employee values("+e.getId()+",'"+e.getName()+"','"+e.getGender()+"',"+e.getSalary()+")");
		System.out.println("Tx done.....");
	}

	public void updateEmployee(Employee e) throws SQLException {
		// TODO Auto-generated method stub
		Statement statement= connection.createStatement();
		statement.executeUpdate("update Employee set name='"+e.getName()+"' where id="+e.getId());
		System.out.println("Update done.....");
	}

	public void deleteEmployee(int id) throws SQLException {
		// TODO Auto-generated method stub
		Statement statement= connection.createStatement();
		statement.executeUpdate("delete from Employee where id="+ id);
		System.out.println("Delete done.....");
	}

	public void printEmployees() throws SQLException {
		// TODO Auto-generated method stub
		Statement statement= connection.createStatement();
		ResultSet rs= statement.executeQuery("select * from Employee");
		while(rs.next()) {
			System.out.println("Id= " + rs.getInt(1) + "\t Name= " + rs.getString(2)+ "\t Gender= " + rs.getString(3) + "\t Salary= " + rs.getInt(4));
		}
		System.out.println("Print done....");
	}
	
	public Employee getEmployeeById(int id) throws SQLException {
		// TODO Auto-generated method stub
		Statement statement= connection.createStatement();
		ResultSet rs= statement.executeQuery("select * from Employee where id=" + id);
		rs.next();
		Employee emp= new Employee(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getInt(4));
		return emp;
	}

}
