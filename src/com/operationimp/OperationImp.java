package com.operationimp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.connect.GetConnection;
import com.operation.Operation;
import com.pojo.PojoEmp;
import com.pojo.PojoUser;

public class OperationImp  implements Operation{

	@Override
	public void register( PojoUser pojoUser) {
		
		
		PreparedStatement preparedStatement;
		try {
			preparedStatement = GetConnection.getConnection().prepareStatement("insert into register values(?,?)");
			preparedStatement.setString(1, pojoUser.getName());
			preparedStatement.setString(2, pojoUser.getPassword());
			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void addEmp(PojoEmp pojoEmp) {
		// TODO Auto-generated method stub
		
		PreparedStatement preparedStatement;
		try {
			preparedStatement = GetConnection.getConnection().prepareStatement("insert into emp values(?,?,?,?,?,?)");
			preparedStatement.setInt(1, pojoEmp.getId());
			preparedStatement.setString(2, pojoEmp.getName());
			preparedStatement.setString(3, pojoEmp.getDepart());
			preparedStatement.setString(4, pojoEmp.getEmail());
			preparedStatement.setString(5, pojoEmp.getPhoneno());
			preparedStatement.setDouble(6, pojoEmp.getSalary());

			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateEmp(PojoEmp pojoEmp) {
		// TODO Auto-generated method stub
		PreparedStatement preparedStatement;
		try {
			preparedStatement = GetConnection.getConnection().prepareStatement("update emp set name=?,department=?,email=?,phone=?,salary=? where id=? ");
			preparedStatement.setString(1, pojoEmp.getName());
			preparedStatement.setString(2, pojoEmp.getDepart());
			preparedStatement.setString(3, pojoEmp.getEmail());
			preparedStatement.setString(4, pojoEmp.getPhoneno());
			preparedStatement.setDouble(5, pojoEmp.getSalary());
			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	}

	@Override
	public void deleteEmp(PojoEmp pojoEmp) {
		// TODO Auto-generated method stub
			PreparedStatement preparedStatement;
			try {
				preparedStatement = GetConnection.getConnection().prepareStatement("delete from emp where id=?");
				preparedStatement.setInt(1, pojoEmp.getId());
				preparedStatement.executeUpdate();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}

	@Override
	public void showEmp(PojoEmp pojoEmp) {
		// TODO Auto-generated method stub
try {
	Statement statement=GetConnection.getConnection().createStatement();
	ResultSet  resultSet=statement.executeQuery("select * from emp");
	while (resultSet.next()) {
		resultSet.getInt(1) ;
		
	}
} catch (Exception e) {
	// TODO: handle exception
}
	}

}
