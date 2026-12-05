package MiniProjectList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.LinkedList;
public class MiniList 
{
    public static void main(String[] args)
    {
        List<Employee> employee=new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of employees ");
        int num=sc.nextInt();
        
        for(int i=0;i<num;i++)
        {
            System.out.println("Enter the details of  "+(i+1)+" employee ");
            System.out.println("Enter the id of employee "+(i+1));
            int id = sc.nextInt();

            System.out.println("Enter the name of employee "+(i+1));
            String name=sc.next();

            System.out.println("Enter the salary of employee "+(i+1));
            double salary=sc.nextDouble();

            employee.add(new Employee(id, name, salary));
            
        }
        for(Employee employee2 : employee)
        {
            System.out.println(employee2);
        }


        // //update name using set()
        // System.out.println("Enter id you want to update the name");
        // int id1=sc.nextInt();
        // boolean found = false;
        // for(Employee e:employee)
        // {
        //     if(e.getId()==id1)
        //     {
        //         System.out.println("Enter the name you wannt to update ");
        //         String updaedname=sc.next();

        //         e.setName(updaedname);
        //         found =true;
        //         break;
        //     }
                  
        // }
        // if(found)
        // {
        //     System.out.println("Employee name updated successfully.");
        // }
        // else
        // {
        //     System.out.println("Employee with id "+id1+" not found.");
        // }

    //     // Removing an emplyoee by id

    //     System.out.println("Enter the id of employee to be removed ");
    //     int id=sc.nextInt();
    //    boolean removed=employee.removeIf(e-> e.getId()==id);
    //    if(removed)
    //     {
    //         System.out.println("Employee with id "+id+" removed successfully.");
    //     }
    //     else
    //     {
    //         System.out.println("Employee with id "+id+" not found.");
    //     } 
    //     for(Employee employee2 : employee)
    //     {
    //         System.out.println(employee2);
    //     }
        
    //     // Sort employees by salary
    //     employee.sort(
    //             Comparator.comparingDouble(Employee::getSalary)
    //         );
    //     for(Employee employee2 : employee)
    //     {
    //         System.out.println(employee2);
    //     }

    //     LinkedList<String> bh = new LinkedList<>();
    //     bh.add("Chomre");
    //     bh.add("Google");
    //     bh.add("Brave");

    //     System.out.println(bh);

    // Get employee using id 

    // System.out.println("Enter the id of employee to be searched ");
    // int id=sc.nextInt();
    // for(Employee e :employee)
    // {
    //     if(e.getId()==id)
    //     {
    //         System.out.println(e);
    //     }
    // }

    //Update salary using id

    // System.out.println("Enter the employee id you want to update its salary");
    // int id3=sc.nextInt();
    // boolean updated=false;
    // for(Employee e:employee)
    // {
    //     if(e.getId()==id3)
    //     {
    //         System.out.println("Enter the updated salary ");
    //         double newsalary=sc.nextDouble();

    //         e.setSalary(newsalary);
    //         updated =true;
    //     }
    // }
    // if(updated == true )
    // {
    //     System.out.println("Salary updated");
    // }
    // else
    // {
    //     System.out.println("Employee id not found");
    // }


    //Delete employee by id 
    // System.out.println("Enter the id you want to delete the employee ");
    // int id4=sc.nextInt();
    // boolean delete=employee.removeIf(e ->e.getId()==id4);

    // if(delete )
    //  {
    //      System.out.println("Employee Deleted");
    //  }
    //  else
    //  {
    //      System.out.println("Employee id not found");
    //  }


    // Display employee whoes salary is greater than 30000
    // employee.sort(
    //     Comparator.comparingDouble(Employee::getSalary)
    // );

    // {
    //     for(Employee e:employee)
    //     {
    //         if(e.getSalary()>=30000)
    //         {
    //             System.out.println(e);
    //         }
    //     }
    // }

    //Sort Employess by salary in descending order
    // employee.sort(
    //     Comparator.comparingDouble(Employee::getSalary).reversed()
    // );
    // for(Employee e : employee)
    // {
    //     System.out.println(e);
    // }

    // }

    // Total number of employess

    // System.out.println("Total number of employess ");
    // int totalemployee= employee.size();
    // System.out.println(totalemployee);
    }
}