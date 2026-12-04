package Stack;
import java.util.Stack;
import java.util.Scanner;
public class StackDemo 
{
    public static void main(String[] args)
    {
        Stack<Integer> stack=new Stack<>();
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the size of the stack");
        int size = sc.nextInt();
        System.out.println("Enter the elements in the stack");
        for(int i=0;i<size;i++)
        {
            int element=sc.nextInt();
            stack.push(element);
        }
        System.out.println(stack);


        System.out.println("remove the");
        stack.pop();
        System.out.println(stack);
    }
}
