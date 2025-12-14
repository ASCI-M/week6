
/**
 * Write a description of class q4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class q4
{   public static void main(String[] args)
    {
        int[] scores = {10,20,30,40,50};
        for(int i = 0; i< scores.length; i++)
        {
            System.out.println(scores[i]);
        }
        
        int sum = 0;
        for(int j = 0; j< scores.length; j++)
        {
            sum = sum + scores[j];
        }
        System.out.println("Sum:" + sum);
        
        int avg = 0;
        for(int k = 0; k< scores.length; k++)
        {
            avg = sum / scores.length;
        }
        System.out.println("Average:" + avg);
        
        int highest = scores[0];
        int lowest = scores[0];
        for(int l = 0; l < scores.length; l++)
        {
            if (scores[l] > highest)
            {
                highest = scores[l];
            }
            if (scores[l] < lowest)
            {
                lowest = scores[l];
            }
        }
        System.out.println("Highest=" + highest);
        System.out.println("Lowest=" + lowest);
        
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the length for the array:");
        int len = scan.nextInt();
        int[] arr = new int[len];
        
        for(int m = 0; m< len; m++)
        {
            System.out.println("Enter value:");
            arr[m] = scan.nextInt();
        }
        for(int n = 0; n< len; n++)
        {
            System.out.println(arr[n]);
        }
    }
}