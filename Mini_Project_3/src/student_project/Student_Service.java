package student_project;

import java.util.HashMap;
import java.util.Map;

public class Student_Service {
	Map<String,Student> student=new HashMap<>();
	
	public boolean student_valid(String enroll)
	{
		if(enroll.matches("^stu\\d{3,}$"))
		{
			return true;
		}
		return false;
	}
	private boolean isEmpty(String value) {
	    return value == null || value.trim().isEmpty();
	}

	
	public void addStudent(Student s) throws Exception
	{
		if(!student_valid(s.getEnroll()))
		{
			throw new StudentException("Invalid Enrollment Number!");
		}
		if(student.containsKey(s.getEnroll()))
		{
			throw new StudentException("Duplicate data found!");
		}
		if(isEmpty(s.getBranch()) || isEmpty(s.getSem()))
		{
			throw new StudentException("Branch/sem should be filled it is mandatory");
		}
		if(s.getPercent()<0)
		{
			throw new StudentException("Percentage is not valid!");
		}
		student.put(s.getEnroll(), s);
		System.out.println(student.get(s.getEnroll()));
	}
	public void deleteStudent(String enroll)throws Exception
	{
		if(student.remove(enroll)==null)
		{
			throw new StudentException("Student data is not found");
		}
	}
	public void branchUpdate(String enroll,String branch)
	{
		student.get(enroll).setBranch(branch);
		System.out.println("Branch is Updated");
	}
	public void searchByEnroll(String en)
	{
		if(student.containsKey(en))
		{
			System.out.println(student.get(en));
		}
	}
	public void Display_Sorted_Student()
	{
		student.values().stream().sorted((s1,s2)->(int)(s2.getPercent()-s1.getPercent())).forEach(System.out::println);
	}
	
	public void displayStudent()
	{
		student.values().forEach(System.out::println);
	}
	
	
	
	
	
	

}
