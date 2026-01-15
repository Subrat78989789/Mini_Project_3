package student_project;




import java.util.Scanner;




public class Student_App {
	
	public static void main(String[] args) {
		
		try {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter Your username:");
			String id=sc.nextLine();
			System.out.println("Enter Your Password:");
			String password=sc.nextLine();
			Student_Login login=new Student_Login();
		boolean result=login.Login(id, password);
		if(!result)
		{
			throw new StudentException("Login Credential are Invalid");
		}
			
			
			
	
			Student_Service service=new Student_Service();
			int key=0;
			do {
	
				System.out.println("*****Student App*****");
				System.out.println("1.Add Student");
				System.out.println("2.Remove Student");
				System.out.println("3.Display Student ");
				System.out.println("4.Update Student Branch");
				System.out.println("5.Search Student by Enrollment Number");
				System.out.println("6.Sorted Student by Percentage");
				System.out.println("7.Exit");
				System.out.print("Enter Your choice:");
				key=sc.nextInt();
			//	Student_Service service=new Student_Service(); //if we initialize it here then on every switch call hashmap become empty
				/*❗ What this means

Every time the menu runs

A new Student_Service object is created

So the HashMap becomes empty again
*/
				switch (key) {
				case 1:
					sc.nextLine();
					System.out.println("Enter Student Name:");
					String name=sc.nextLine();
					System.out.println("Enter Student Enrollment:");
					String enroll=sc.nextLine();
					System.out.println("Enter Student Branch:");
					String branch=sc.nextLine();
					System.out.println("Enter Student semester:");
					String sem=sc.nextLine();
					System.out.println("Enter Student Percent:");
					Double p=sc.nextDouble();
				Student s=new Student(name,enroll,branch,p,sem);
				service.addStudent(s);
				System.out.println("Student is added successfully:"+s.getEnroll());
				break;
				case 2:
					sc.nextLine();
					System.out.println("Enter enrollment no.:");
					String enroll_no=sc.nextLine();
					service.deleteStudent(enroll_no);
					System.out.println("Student is successfully removed:");
					break;
				case 3:
					sc.nextLine();
					System.out.println("Displaying Students:");
					service.displayStudent();
					break;
				case 4:
					sc.nextLine();
					System.out.println("Enter enrollment no:");
					String enro=sc.nextLine();
					System.out.println("Enter Branch:");
					String br=sc.nextLine();
					
					service.branchUpdate(enro, br);
					break;
				case 5:
				sc.nextLine();
					System.out.println("Enter enrollment no:");
					String enrr=sc.nextLine();
					service.searchByEnroll(enrr);
					break;
				case 6:
					sc.nextLine();
					service.Display_Sorted_Student();
					break;
					
				case 7:
					System.out.println("Exit.....");
					break;
				
					
				default:
					throw new IllegalArgumentException("Unexpected value: " + key);
				}
				
			}
			while(key>0 && key<7);
			
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
