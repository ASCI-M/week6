
/**
 * Write a description of class q3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class q3
{   public static void main(String[] args)
    {
        String[] student = {"Saroj", "Sushant", "Ujjwal", "Rabina", "Sandesh"};
        
        for(int i = 0; i< student.length; i++)
        {
            System.out.println(student[i]);
        }
        
        System.out.println(student[2]);
        
        student[4] = "Sushov";
        System.out.println(student[4]);
        
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a new name: ");
        String name = scan.nextLine();
        System.out.println("Enter index:");
        int i = scan.nextInt();
        
        student[i] = name;
        for(int j = 0; j< student.length; j++)
        {
            System.out.println(student[j]);
        }
    }
}