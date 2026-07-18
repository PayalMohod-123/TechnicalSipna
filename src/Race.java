/*
 * Track Length = 1000m
 * Day1 - A beats B by 100m Or 10 sec
 * Day2 - A&B , speed, TL = 1000
 * B is injured at 50m less than half of track length 
 * Therefore speed of B is reduced by 50%
 * Find the time in that A beats the B 
 */
import java.util.*;

public class Race
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Player Name : ");
        String a = sc.nextLine();
        System.out.print("Enter Second Player Name : ");
        String b = sc.nextLine();
        double trackLength = 1000;
        double bSpeed = 10;          
        double aTime = 90;           
        double injuryPoint = (trackLength / 2) - 50;  
        double reducedSpeed = bSpeed / 2;              
        double timeBeforeInjury = injuryPoint / bSpeed;
        double remainingDistance = trackLength - injuryPoint;
        double timeAfterInjury = remainingDistance / reducedSpeed;
        double bTime = timeBeforeInjury + timeAfterInjury;
        double difference = bTime - aTime;
        System.out.println("\n----- Result -----");
        System.out.println("Time taken by " + a + " = " + aTime + " sec");
        System.out.println("Time taken by " + b + " = " + bTime + " sec");
        System.out.println(a + " beats " + b + " by " + difference + " seconds.");
    }
}