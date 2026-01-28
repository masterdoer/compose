package com.wip.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.sql.SQLException;
import java.sql.Statement;

import com.wip.model.Employee;
import com.wip.util.MyDbConnection;

public class EmployeeDaoImpl implements EmployeeDao {
	Connection con;
	PreparedStatement ps;
	Statement stmt;
	ResultSet rs;

	@Override
	public void createEmployee(Employee employee) {
		try {
			con = MyDbConnection.getDbConnection();
			ps = con.prepareStatement("insert into employee (empno,ename) values(?,?)");
			ps.setInt(1, employee.getEmpno());
			ps.setString(2, employee.getEname());

			int noofrows = ps.executeUpdate();
			System.out.println(noofrows + " inserted successfully !!!");
		} catch (SQLException e) {

			e.printStackTrace();
		}
	}

	@Override
	public void viewEmployee() {
		try {
			con = MyDbConnection.getDbConnection();
			stmt = con.createStatement();
			rs = stmt.executeQuery("select * from employee");
			while (rs.next()) {
				Employee emp = new Employee();
				emp.setEmpno(rs.getInt(1));
				emp.setEname(rs.getString(2));
				System.out.println(emp);

			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

	}
}
