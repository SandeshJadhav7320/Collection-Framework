import java.util.ArrayList;
import java.util.Scanner;
class ListDemo 
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<String> al=new ArrayList<>();
         System.out.println("Enter the size of the list ");
         int size=sc.nextInt();
        System.out.println("Enter the elements in the list ");
        String str;
        for(int i=0;i<size;i++)
        {
            str=sc.nextLine();
            al.add(str);
        }
        
        System.out.println(al);
    }
}