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

    // Heighest salary of the employee
    // Employee maxSalary=employee.get(0);
    // for(Employee e:employee)
    // {
    //     if(e.getSalary()>maxSalary.getSalary())
    //     {
    //         maxSalary=e;
    //     }
    // }

    // System.out.println("Highest Salary of the employee is  "+maxSalary);

    // Using stream api

    // Employee heighest=employee.stream()
    //     .max(Comparator.comparingDouble(Employee::getSalary))
    //     .orElse(null);

    // System.out.println("Highest Salary of the employee is  "+heighest);

    // Second heighest salary
    // Employee maxSalary = null;
    // Employee secondSalary = null;

    // for(Employee e:employee)
    // {
    //     if(maxSalary==null || e.getSalary()>maxSalary.getSalary())
    //     {
    //         secondSalary=maxSalary;
    //         maxSalary=e;
    //     }

    //     else if(secondSalary==null  || e.getSalary()>secondSalary.getSalary())
    //     {
    //         e=secondSalary;
    //     }
    // }

    // System.out.println("Second heightest salary is "+secondSalary);

    // Thired Highest salary

    // Employee maxSalary = null;
    // Employee secondSalary = null;
    // Employee thirdSalary = null;

    // for(Employee e : employee)
    // {
    //     double salary = e.getSalary();

    //     if(maxSalary == null || salary > maxSalary.getSalary())
    //     {
    //         thirdSalary = secondSalary;
    //         secondSalary = maxSalary;
    //         maxSalary = e;
    //     }
    //     else if(secondSalary == null || salary > secondSalary.getSalary())
    //     {
    //         thirdSalary = secondSalary;
    //         secondSalary = e;
    //     }
    //     else if(thirdSalary == null || salary > thirdSalary.getSalary())
    //     {
    //         thirdSalary = e;
    //     }
    // }

    // if(thirdSalary != null)
    // {
    //     System.out.println("Third highest salary: " + thirdSalary);
    // }
    // else
    // {
    //     System.out.println("Third highest salary is not available");
    // }

    // Duplicate salary

    // for(int i=0;i<employee.size();i++)
    // {
    //     for(int j=i+1;j<employee.size();j++)
    //     {
    //         if(employee.get(i).getSalary()==employee.get(j).getSalary())
    //         {
    //             System.out.println("duplicate salary is :"+employee.get(i).getSalary());
    //         }
    //     }
    // }


    // // Lower Salary of the employee
    // Employee lowest=employee.get(0);
    // for(Employee e:employee)
    // {
    //     if(e.getSalary()<lowest.getSalary())
    //     {
    //         lowest=e;
    //     }
    // }

    // System.out.println("Lowset salary is : "+lowest);

    // Reverse array list 
    // List<String> al=new ArrayList<>();
    // al.add("Sandesh");
    // al.add("Vivek");
    // al.add("Suraj");
    // al.add("Harsh");

    // int length=al.size();
    // for(int i =length-1;i>=0;i--)
    // {
    //     System.out.println(al.get(i));
    // }

    // //Reverse using collection method 
    // Collections.reverse(al);
    // System.out.println("Reversed ArrayList: " + al);


    // // User having same name 
    // for(int i=0;i<employee.size();i++)
    // {
    //     for(int j=i+1;j<employee.size();j++)
    //     {
    //         if(employee.get(i).getName().equalsIgnoreCase(employee.get(j).getName()))
    //         {
    //             System.out.println("Duplicate name is : "+employee.get(i).getName());
    //         }
    //     }
    // }


    // // Average salary of all employess
    // int totaluser=employee.size();
    //     double totalSalary=0;
    //     for(Employee e:employee)
    //     {
    //         totalSalary+=e.getSalary();
    //     }

    // System.out.println("Total Salary is : "+totalSalary);
    // System.out.println("Average of all employee "+(totalSalary/totaluser));

    // // Search employee by name
    // System.out.println("Enter the empployee name ");
    // String empname=sc.nextLine();
    // for(Employee e: employee)
    // {
    //     if(e.getName().equals(empname))
    //     {
    //         System.out.println(e);
    //     }
    // }

    // employees who salary is bettween 30000 to 50000

    // for(Employee e :employee)
    // {
    //     if(e.getSalary()>30000 && e.getSalary()<50000)
    //     {
    //         System.out.println(e);
    //     }
    // }

    // remove employee whos salary is less the 25000

    // boolean delete=employee.removeIf(e ->e.getSalary()<25000);
    // if(delete)
    // {
    //     System.out.println("Delete employee successfuly");
    // }
    // else
    // {
    //     System.out.println("Employee not found");
    // }
    

    // for(Employee employee2 : employee)
    //     {
    //         System.out.println(employee2);
    //     }

    



    }
}