package com.jdbc.bhalu.dao;
import com.jdbc.bhalu.entity.*;
import java.sql.*;
public interface EmployeeDao {

	public void saveEmployee(Employee e) throws SQLException;
	public void updateEmployee(Employee e)throws SQLException;
	public void deleteEmployee(int id)throws SQLException;
	public void printEmployees()throws SQLException;
	public Employee getEmployeeById(int id)throws SQLException;
}
