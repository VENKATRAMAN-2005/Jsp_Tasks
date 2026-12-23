package Service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import Model.Staffmodel;

public class Staffservice {

String insert="insert into staffregister(staff_id,staff_name,staff_role,staff_password,staff_email)"
			+ "values(?,?,?,?,?)";
//Scanner sc=new Scanner(System.in);
Dbconnection db=new Dbconnection();
Connection conn=db.connection();

	public String staffservice(Staffmodel staffmodel) {
		String result=null;
//		 System.out.println("enter the  id:");
//		 String id=sc.nextLine();
//		 System.out.println("enter the name:");
//		 String name=sc.nextLine();
//		 System.out.println("enter the role:");
//		 String role=sc.nextLine();
//		 System.out.println("enter the password:");
//		 String password=sc.nextLine();
//		 System.out.println("enter email");
//		 String email=sc.nextLine();
	
		try {
			PreparedStatement ps=conn.prepareStatement(insert);
			ps.setString(1,staffmodel.getStaff_id());
			ps.setString(2,staffmodel.getStaff_name());
			ps.setString(3,staffmodel.getStaff_role());
			ps.setString(4,staffmodel.getStaff_password());
			ps.setString(5,staffmodel.getStaff_email());
			  
//			ps.setString(1, id);
//			ps.setString(2, name);
//			ps.setString(3, role);
//			ps.setString(4, password);
//			ps.setString(5, email);
			System.out.println("success2");
			int row=ps.executeUpdate();
			if(row==1) {
				System.out.println(row+"inserted ");
				result="staff register successfully";
			}
		} catch (SQLException e) {
			System.out.println("sucess");
			System.out.println(e.getMessage());
          result="staff details not registered";
		}
	return result;
		}
	
	String login="select * from staffregister where staff_id=? and staff_password=?";
	
	public String loginpage(Staffmodel staffmodel) {
		String response=null;
		try {
			PreparedStatement ps= conn.prepareStatement(login);
			ps.setString(1, staffmodel.getStaff_id());
			ps.setString(2, staffmodel.getStaff_password());
		ResultSet rs=ps.executeQuery();

		if(rs.next())//1 row  
		{
			response="login successfull";
		}else {
			response="display Invalid Username or Password";
		}
		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		   response=e.getMessage();
		}
		return response;
	}
}
