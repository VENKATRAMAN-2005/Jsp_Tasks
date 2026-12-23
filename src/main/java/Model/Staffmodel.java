package Model;

public class Staffmodel {
private String staff_id;
private String staff_name;
private String staff_role;
private String staff_password;
private String staff_email;
public Staffmodel(String staff_id, String staff_name, String staff_role, String staff_password, String staff_email) {
	this.staff_id = staff_id;
	this.staff_name = staff_name;
	this.staff_role = staff_role;
	this.staff_password = staff_password;
	this.staff_email = staff_email;
}
public Staffmodel() {
	// TODO Auto-generated constructor stub
}
public String getStaff_id() {
	return staff_id;
}
public void setStaff_id(String staff_id) {
	this.staff_id = staff_id;
}
public String getStaff_name() {
	return staff_name;
}
public void setStaff_name(String staff_name) {
	this.staff_name = staff_name;
}
public String getStaff_role() {
	return staff_role;
}
public void setStaff_role(String staff_role) {
	this.staff_role = staff_role;
}
public String getStaff_password() {
	return staff_password;
}
public void setStaff_password(String staff_password) {
	this.staff_password = staff_password;
}
public String getStaff_email() {
	return staff_email;
}
public void setStaff_email(String staff_email) {
	this.staff_email = staff_email;
}



}
