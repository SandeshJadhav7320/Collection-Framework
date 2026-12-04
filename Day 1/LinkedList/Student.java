package LinkedList;
import java.util.LinkedList;
import java.util.Scanner;

public class Student 
{
     public static void main(String[] args) 
    {
      LinkedList<String> ll = new LinkedList<>();
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter the number of students ");
      int num=sc.nextInt();
      System.out.println("Enter the students names ");
      for(int i=0;i<num;i++)
      {
        String name=sc.next();
        ll.add(name);
      }

      System.out.println("Add student at first position. And Enter the name of user ");
      String firstname=sc.next();
      ll.addFirst(firstname);

    


      System.out.println(ll);
    }
}

