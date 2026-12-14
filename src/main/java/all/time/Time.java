/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package all.time;

/**
 *
 * @author PT
 */
import java.util.Scanner;
public class Time {
public static Scanner input=new Scanner(System.in);
    public static void main(String[] args) {
        
        int time=0;
        System.out.println("enter the time in second here");
    time=input.nextInt();
    int  hour=time/3600;
    int minutes=(time-(hour*3600))/60;
    int seconds= time-((hour*3600)+(minutes*60));
    
    System.out.println("the time is : "+hour+':'+minutes+':'+seconds);
    }
}
