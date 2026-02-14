package com.nt.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.nt.model.Employee;
@Repository("oracledao ") 
@Profile({"uat","prod"})
public class OracleEmployeedao implements IEmployeedao {
	private  final static String GET_EMPS_BY_DESG="SELECT EMPNO,ENAME,JOB,SAL FROM EMP WHERE job IN(?,?,?)ORDER BY JOB";
    private  final static  String INSERT_EMP_QUERY="INSERT INTO EMP(EMPNO,ENAME,JOB,SAL)VALUES(ENO_SEQ1.NEXTVAL,?,?,?)";
	
	
	@Autowired
	private DataSource ds;

	public List<Employee> showEmployeesByDesgs(String desg1, String desg2, String desg3) throws Exception {
		
		List<Employee> list=null;
	
		try(//get pooled jdbc con object
		Connection con=ds.getConnection();
				PreparedStatement ps=con.prepareStatement(GET_EMPS_BY_DESG);
				
				
				){
					ps.setString(1,desg1);
					ps.setString(2,desg2);
					ps.setString(3,desg3);
					
					// excute query
					
					try(ResultSet rs=ps.executeQuery()){
						//
						list=new ArrayList<Employee>();
						while(rs.next()) {
							
							
							Employee emp=new Employee();
							emp.setEno(rs.getInt(1));
							emp.setEname(rs.getString(2));
							emp.setDesg(rs.getString(3));
							emp.setSalary(rs.getFloat(4));
							list.add(emp);
						}
					}
		}//try2
		catch(SQLException se) {
			throw se;//Exception rethrowing
		}
		catch(Exception e) {
			throw e;//Exception rethrowing
			
		}
		
		return list;
	}
	public int insert(Employee emp)throws Exception{
		
		try(
				Connection con=ds.getConnection();
				//create jdbc preparedStstement object
				PreparedStatement ps=con.prepareStatement(INSERT_EMP_QUERY);
				){
			
			//SET values
			ps.setString(1,emp.getEname());
			ps.setString(2,emp.getDesg());
			ps.setDouble(3,emp.getSalary());
			
			int result=ps.executeUpdate();
			return result;
		}
		
		
		catch(SQLException se) {
			se.printStackTrace();
			return 0;
		}
		catch(Exception e) {
			e.printStackTrace();
			
			return 0;
		}
		
	}
	@Override
	public String registerEmployee(Employee emp) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	
}
