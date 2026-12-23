package controller;

import java.io.IOException;
import java.io.PrintWriter;

import Model.Staffmodel;
import Service.Staffservice;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/stafflogin")
public class Stafflogincontroller extends HttpServlet {

	 Staffmodel staffmodel= new Staffmodel();
	@Override
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException {
		String id=request.getParameter("id");
		String password= request.getParameter("password");
		
		staffmodel.setStaff_id(id);
		staffmodel.setStaff_password(password);
		
		Staffservice staffservice= new Staffservice();
String	result	=staffservice.loginpage(staffmodel);


if(result.equals("login successfull")) {
	response.sendRedirect("displayappointment");
}
else {
	response.setContentType("text/html");
PrintWriter out	=response.getWriter();
out.println("<h1>"+result+"</h1>");	
}
	}
}
