
/**
 * Write a description of class q6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q6
{     public static void main(String[] args)
    {
        int[][] Marks = {{80,75},{90,88}};
        System.out.println("Nepali\tEnglish");
        for(int i = 0; i < Marks.length; i++)
        {
            for(int j = 0; j < Marks[i].length; j++)
            {
                System.out.print("Mark" + (j+1) + ":" + Marks[i][j] + " ");
            }
            System.out.println();
        }
    }
}