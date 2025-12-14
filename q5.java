
/**
 * Write a description of class q5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class q5
{   public static void main(String[] args)
    {
        String[] district = {"Morang", "Kathmandu", "Kaski", "Sindhuli"};
        for(int i = 0; i< district.length; i++)
        {
            System.out.println((i+1) + "." + district[i]);
        }
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the length for the array:");
        int len = scan.nextInt();
        scan.nextLine();
        
        String[] arr = new String[len];
        
        for(int j = 0; j< len; j++)
        {
            System.out.println("Enter value:");
            arr[j] = scan.nextLine();
        }
        for(int n = 0; n< len; n++)
        {
            System.out.println(arr[n]);
        }
    }
}