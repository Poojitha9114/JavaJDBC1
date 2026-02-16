package com.dynamiccon;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

import java.sql.Statement;
import java.util.Scanner;

public class DynamicConnectionTest {

	public static Connection myCon() {
		Connection con=null;
		try {
			//Dynamic Connection
			//Step-1 Create object for Driver class  & Step-2 Register with DriverManager
			Class.forName("com.mysql.cj.jdbc.Driver");
			//Step-3 DriverManager will return Connection
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/nnrg", "nnrg_user", "nnrg123");
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}
	public int insert() {
		int res=0;
		try {
			Connection con=DynamicConnectionTest.myCon();
			String sql="insert into student values(101, 'James', 'bond@gmail.com', 'raw', 'male', 24)";
			Statement st=con.createStatement();
			res=st.executeUpdate(sql);
		}catch (Exception e) {
			e.printStackTrace();
		}
		return res;
	}	
	public int update() {
		int res=0;
		try {
			Connection con=DynamicConnectionTest.myCon();
			String sql="update student set std_name='James Bond', "
					+ "std_email='jamesbond@gmail.com', "
					+ "std_course='agent' where std_id=101";
			Statement st=con.createStatement();
			res=st.executeUpdate(sql);
		}catch (Exception e) {
			e.printStackTrace();
		}
		return res;
	}
	public int delete() {
		int res=0;
		try {
			Connection con=DynamicConnectionTest.myCon();
			String sql="delete from student where std_id=101";
			Statement st=con.createStatement();
			res=st.executeUpdate(sql);
		}catch (Exception e) {
			e.printStackTrace();
		}
		return res;
	}
	public void fetch() {
		try {
			Connection con=DynamicConnectionTest.myCon();
			String sql="select * from student";
			Statement st=con.createStatement();
			
			ResultSet rs=st.executeQuery(sql);
			while(rs.next()) {
				System.out.println(rs.getInt("std_id"));
				System.out.println(rs.getString("std_name"));
				System.out.println(rs.getString("std_email"));
				System.out.println(rs.getString("std_course"));
				System.out.println(rs.getString("gender"));
				System.out.println(rs.getInt("std_age"));
				
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
//		Connection con=DynamicConnectionTest.myCon();
//		System.out.println(con);
		Scanner sc=new Scanner(System.in);
		System.out.println("Click 1 to Insert ");
		System.out.println("Click 2 to Update ");
		System.out.println("Click 3 to Delete ");
		System.out.println("Click 4 to Fetch ");
		
		DynamicConnectionTest dct=new DynamicConnectionTest();
		
		switch(sc.nextInt()) {
		case 1 -> {
			
			int res=dct.insert();
			if(res>0) {
				System.out.println("Record Inserted Successfully: "+res);
			}else {
				System.out.println("Something went wrong");
			}	
		}
		case 2 ->{
			int res=dct.update();
			if(res>0) {
				System.out.println("Record Updated Successfully: "+res);
			}else {
				System.out.println("Something went wrong");
			}
		}
		case 3 ->{
			int res=dct.delete();
			if(res>0) {
				System.out.println("Record Deleted Successfully: "+res);
			}else {
				System.out.println("Something went wrong");
			}
		}
		case 4 ->{
			dct.fetch();
		}
		default ->{
			System.out.println("Enter Valid Input ");
		}
		
		}
		
		

	}

}
