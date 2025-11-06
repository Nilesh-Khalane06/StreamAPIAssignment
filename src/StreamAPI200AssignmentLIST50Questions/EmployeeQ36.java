package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeQ36 {
	public static void main(String[] args) {
		List<Demo> list=Arrays.asList(
				new Demo(1, "IT"),
				new Demo(2, "SCI"),
				new Demo(4, "SCI"),
				new Demo(3, "ENG")
				);
		
		List<String> l=list.stream()
		.map(Demo::getDepartment)
		.distinct()
		.collect(Collectors.toList());
		
		System.out.println("Uniqe Departmets: "+l);
		
		
		
	}

}


class Demo{
	int id;
	String department;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	@Override
	public String toString() {
		return "Demo [id=" + id + ", department=" + department + "]";
	}
	public Demo(int id, String department) {
		super();
		this.id = id;
		this.department = department;
	}
	
}

