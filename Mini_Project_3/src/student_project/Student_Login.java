package student_project;

public class Student_Login {
	private String username="admin";
	private String pwd="admin@123";
	public  boolean Login(String username,String pwd)
	{
		if(username.equals(this.username) && pwd.equals(this.pwd) )
		{
			return true;
		}
		return false;
	}

}
