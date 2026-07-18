//university -> department->Professors-> course
import java.util.*;
class Course
{
	String cName;
	int credits;
    Course(String cName,int credits)
	{
		this.cName=cName;
		this.credits=credits;
	}
    void showCourse()
    {
    		System.out.println("Course : "+cName+" | Credits : "+credits);
    }
}
class Professor
{   
	String pname;
	List<Course> courses;
	Professor(String pname)
	{
		this.pname=pname;
		this.courses=new ArrayList<>();
	}
	void addCourse(Course c)
	{
		courses.add(c);
	}
	void showProfessor()
	{
		System.out.println("Professor : "+pname);
		for(Course c : courses)
		{
			c.showCourse();
		}
	}
}
class Department
{   
	String dName;
	List<Professor>professors;
	Department(String dName)
	{
		this.dName=dName;
	}
	void addProfessor(Professor p)
	{
		professors.add(p);
	}
	void showDepartment()
	{
		System.out.println("Department : "+dName);
		for(Professor f : professors)
		{
			f.showProfessor();
		}
	}
}
class University
{
	String uName;
	List<Department>departments;
	University(String uName)
	{
		this.uName=uName;
		this.departments = new ArrayList<>();
	}
	void addDepartment(Department d)
	{
		departments.add(d);
	}
	void showUniversity()
	{
		System.out.println("University : "+uName);
		for(Department d : departments)
		{
			d.showDepartment();
		}
	}
}
public class Course001 {

	public static void main(String[] args)
	{
		//Create the course.
		Course java=new Course("Java Programming",4);
		Course dbms=new Course("Database System",3);
		Course ai=new Course("Artificial Intelligence",5);
		Course ml=new Course("Machine Learning",5);
		Course ds=new Course("Data Science",3);
		Course sql=new Course("SQL",2);
		Course genai=new Course("Gen AI",1);
		
		//create the professor and assign the courses.
		Professor prof_1=new Professor("Dr. Sharma");
	    prof_1.addCourse(java);
	    prof_1.addCourse(dbms);
	    Professor prof_2=new Professor("Dr. Mehta");
	    prof_2.addCourse(ai);
		Professor prof_3=new Professor("Dr. Verma");
		prof_3.addCourse(ml);
		prof_3.addCourse(ds);
		
		
		//Create the Departments and Assign the Professors.
		Department cs= new Department("Computer Science");
		cs.addProfessor(prof_1);
		cs.addProfessor(prof_2);
		Department it= new Department("Information Technology");
		//In the IT 
		it.addProfessor(new Professor("Dr. Gupta"));
		Department aids= new Department("AIDS");
		aids.addProfessor(prof_3);
		aids.addProfessor(prof_1);
		
		
		//Create the Universities and Assign the department
		University uni_1=new University("SGBA University");
		uni_1.addDepartment(cs);
		uni_1.addDepartment(it);
		University uni_2=new University("Pune University");
		uni_2.addDepartment(aids);
		
		//Show university
		uni_1.showUniversity();

	}

}