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
public class Staffcontroller extends HttpServlet {
public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException{
	
	String id =request.getParameter("id");
	String name=request.getParameter("name");
	String role=request.getParameter("role");
	String password=request.getParameter("password");
	String email=request.getParameter("email");
	
	Staffmodel model=new Staffmodel(id,name,role,password,email);
	Staffservice service=new Staffservice();
	String result=service.staffservice(model);
	PrintWriter out=response.getWriter();//=>message
	out.println("<h1 style='color:green'>"+result+"</h1>");
	
}
}
