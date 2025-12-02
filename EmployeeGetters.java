class Employee{
private int salary; private String name;
public Employee(int s, String n){ salary=s; name=n; }
public int getSalary(){ return salary; }
public String getName(){ return name; }
public void setName(String n){ name = n; }
}
public class EmployeeGetters{
public static void main(String[] args){
Employee e = new Employee(50000, "Bob");
System.out.println(e.getName()+" "+e.getSalary());
}
}