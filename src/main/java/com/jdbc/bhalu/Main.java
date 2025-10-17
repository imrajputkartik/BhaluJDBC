package com.jdbc.bhalu;
import com.jdbc.bhalu.entity.*;
import com.jdbc.bhalu.dao.*;
import java.sql.*;
public class Main {

	public static void main(String[] args) throws SQLException{
		// TODO Auto-generated method stub

		Employee e1= new Employee(5, "akash", "male", 9494);
		EmployeeDao edao= new EmployeeDaoImpl();
		//edao.saveEmployee(e1);
		//edao.updateEmployee(e1);
		//edao.deleteEmployee(6);
		//edao.printEmployees();
		System.out.println(edao.getEmployeeById(2));
		
		System.out.println("project execute......");
	}

}
