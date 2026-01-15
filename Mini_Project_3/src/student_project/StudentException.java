package student_project;

public class StudentException extends Exception 
{
	public StudentException(String message)
	{
		super(message);
		System.out.println(message);
	}

}
