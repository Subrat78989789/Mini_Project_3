package student_project;



public class Student {
	
	public Student(String name, String enroll, String branch,double percent,String sem) {
		
		this.name = name;
		this.enroll = enroll;
		this.branch = branch;
		this.percent=percent;
		this.sem=sem;
	}
	private String name;
	private String enroll;
	private String branch;
	private String sem;
	private double percent;

	public void setBranch(String branch)
	  {
		this.branch=branch;
	   }
	
	public String getName() {
		return name;
	}
	public String getEnroll() {
		return enroll;
	}
	public String getBranch() {
		return branch;
	}
  

	public String getSem() {
		return sem;
	}
	public double getPercent() {
		return percent;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", enroll=" + enroll + ", branch=" + branch + ", sem=" + sem + ", percent="
				+ percent + "]";
	}
	
	
	

}
