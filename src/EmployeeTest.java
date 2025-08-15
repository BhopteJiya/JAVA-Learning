import java.util.Scanner;
public class EmployeeTest
{
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        String name, dept_n;
        int sal;

        System.out.println("enter name");
        name = s.nextLine();

        System.out.println("dept name");
        dept_n = s.nextLine();

        System.out.println("sal");
        sal = s.nextInt();
        Employee e1 = new Employee();

        e1.setName(name);
        e1.setDept_name(dept_n);
        e1.setSalary(sal);

        System.out.println("name" + e1.getName());
        System.out.println("dept" + e1.getDept_name());
        System.out.println("sal" + e1.getSalary());

    }
    }
