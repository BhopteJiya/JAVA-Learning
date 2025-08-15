public class Employee
{
    public String name;
    public String dept_name;
    public int salary;

    public void setName(String a){
        name=a;
    }
    public void setDept_name(String b){
        dept_name=b;
    }
    public void setSalary(int s){
        salary=s;
    }
    public  String getName(){
        return name;
    }
    public String getDept_name(){
        return dept_name;
    }
    public int getSalary(){
        return salary;
    }
}
