
/**
 * Write a description of class q7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class q7
{   public static void main(String[] args)
    {
        String[][] Seats = new String[2][3];
        
        Scanner scan = new Scanner(System.in);
        
        Seats[0][0] = "Annie";
        Seats[0][1] = "";
        Seats[0][2] = "Jack";
        Seats[1][0] = "Rico";
        Seats[1][1] = "";
        Seats[1][2] = "Luca";
        
        for (int i = 0; i < Seats.length; i++)
        {
            for (int j = 0; j < Seats[i].length; j++)
            {
                if (Seats[i][j] == "")
                {
                    System.out.print("[empty] ");
                }
                else
                {
                System.out.print(Seats[i][j] + " ");
                }   
            }
            System.out.println();
        }
    }
}