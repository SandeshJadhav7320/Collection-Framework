package ArrayList;
import java.util.ArrayList;
import java.util.Scanner;
public class Main 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        ArrayList<Student>student = new ArrayList<>();
       System.out.println("Enter the number of students ");
       int num=sc.nextInt();
       for(int i=0;i<num;i++)
       {
        System.out.println("Enter the details of student "+(i+1));

        System.out.print("Enter the ID of student "+(i+1));
        int id =sc.nextInt();
        
        System.out.print("Enter the name of student "+(i+1));
        String name = sc.next();

        System.out.print("Enter the marks of student "+(i+1));
        int marks =sc.nextInt();

        student.add(new Student(id,name,marks));

       }

        for (Student student2 : student) 
        {
            System.out.println(student2);
        }

        System.out.println(student.get(0));

        student.remove(2);

        System.out.println("After removing ");
        student.forEach(System.out::println );
        


        

    }
}
