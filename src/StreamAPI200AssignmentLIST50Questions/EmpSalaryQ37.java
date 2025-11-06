package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

//Given a list of Employee objects, sort them by salary (ascending)

public class EmpSalaryQ37 {
	public static void main(String[] args) {
		
		List<Demo1> list=Arrays.asList(
				new Demo1(1, "Nilesh", 4000),
				new Demo1(2, "Gopal", 500),
				new Demo1(3, "Nilima",3300),
				new Demo1(4, "Chetan", 1000)

				);
		
		List<Demo1> l=list.stream()
		.sorted(Comparator.comparing(Demo1::getSalary).reversed())
		.collect(Collectors.toList());
		
		System.out.println("Sorted by salary: ");
		l.forEach(System.out::println);
		
	}

}

class Demo1{
	int id;
	String name;
	double salary;
	public Demo1(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Demo [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
}