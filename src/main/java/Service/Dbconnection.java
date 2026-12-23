package Service;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbconnection {

	String url="jdbc:mysql://localhost:3306/StaffRegistration";
	String username="root";
	String password="maha";
	
	public Connection connection() {
		Connection conn=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 conn=DriverManager.getConnection(url,username,password);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
		System.out.println(e.getMessage());
		 }
			return conn;
}
	public static void main(String[]args) {
		Dbconnection db=new Dbconnection();
//		System.out.println(db.connection());
	
		
	}
}
