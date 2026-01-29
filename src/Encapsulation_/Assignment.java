package Encapsulation_;

public class Assignment {
public int emp_id;
public String name;
private double salary;
public void setSalary(double amount) {
	if(amount>0) {
		salary = amount;
	}
}
public double get(String name,int id) {
	return salary;
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Assignment emp = new Assignment();
		emp.setSalary(2000);
   System.out.println(emp.get("sagar", 987));
	}

}
