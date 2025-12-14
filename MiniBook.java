
/**
 * Write a description of class MiniBook here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MiniBook
{ public static void main(String[] args){
    String[] categories={"Fiction" , "Nepali"};
    String[][] titles=new String[2][1];
    double[][] prices=new double[2][1];
    titles[0][0]="Transit";
    titles[1][0]="Devi";
    prices[0][0]=750.00;
    prices[1][0]=600.00;
    System.out.println("Categories\tName\t\tPrice");
    int m=-1;
    for(int i=0;i<categories.length;i++){
        System.out.print(categories[i]+"\t\t");
        m++;
        
        for(int j=m ; j<titles.length ; j++){
            
            System.out.print(titles[j][0]+"\t\t");
            System.out.print(prices[j][0]+"\n");
            break;
            
                }
            }}
    }
