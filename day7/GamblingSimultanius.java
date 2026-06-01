package day7;

import java.util.Scanner;

/*UC1 = As a Gambler, would start with a stake of$100 every day and bet$1 every game.
 *UC2 = As a Gambler make $1 bet so either win or loose $1
 *UC3 = As a Calculative Gambler if won or lost 50% of the stake, would resign for the day
 *UC4 = After 20 days of playing every day would like to know the total amount won or lost.
 *UC5 = Each month would like to know the days won and lost and by how much. 
 *UC6 = Would also like to know my luckiest day where I won maximum and my unluckiest day where I lost maximum
 *UC7 = If won would like to continue playing next month or stop Gambling
 */

public class GamblingSimultanius {

	 	static int totalAmount = 0;
	 	static int winCount = 0;
	    static int lostCount = 0;
	    static int currentWin = 0;
	    static int currentLost = 0;
	    static int maxWin = 0;
	    static int maxLost = 0;
	    static int luckiestDay = 0;
	    static int unluckiestDay = 0;
	    public static void main(String ares[]) {
	    	Scanner sc = new Scanner(System.in);
	    	totalAmount=play();
	    	while(totalAmount>0) {
	    		System.out.println("Do you want to continue game y or n");
	    		char c= sc.next().charAt(0);
	    		if(c=='y') {
	    			totalAmount=play();
	    		}
	    	}
	    	if(totalAmount<=0) {
	    	 System.out.println("Stop Gambling");
	    	}
	    	
	    }
	    
	    public static int play() {
	        for(int day=1;day<=20;day++) {
	           playOneDay(day);
	        }
	       int totalAmount= printReport();
	       return totalAmount;
	    }
	    
	    public static void playOneDay(int day) {
	        int stake = 100;
	        while(stake>50 && stake <150) {
	            if(randomGenerate() == 1)
	                stake++;
	            else
	                stake--;
	        }
	        if(stake == 150) {
	            System.out.println("Day " + day + " : Won");
	            totalAmount += 50;
	            winCount++;
	            updateWinStreak(day);
	        }
	        else {
	            System.out.println("Day " + day + " : Lost");
	            totalAmount -= 50;
	            lostCount++;
	            updateLossStreak(day);
	        }
	    }

	    public static void updateWinStreak(int day) {
	        currentWin++;
	        currentLost = 0;
	        if(currentWin > maxWin) {
	            maxWin = currentWin;
	            luckiestDay = day;
	        }
	    }

	    public static void updateLossStreak(int day) {
	        currentLost++;
	        currentWin = 0;
	        if(currentLost > maxLost) {
	            maxLost = currentLost;
	            unluckiestDay = day;
	        }
	    }

	    public static int randomGenerate() {
	        return (int)(Math.random() * 2);
	    }

	    public static int printReport() {
	        System.out.println("\n------ Monthly Report ------");
	        System.out.println("Total win days = " + winCount);
	        System.out.println("Total loss days = " + lostCount);
	        System.out.println(
	                "Luckiest day = " + luckiestDay +
	                " with profit = " + (maxWin * 50));
	        System.out.println(
	                "Unluckiest day = " + unluckiestDay +
	                " with loss = " + (maxLost * 50));
	        if(totalAmount >= 0)
	            System.out.println("Total profit = " + totalAmount);
	        else
	            System.out.println("Total loss = " + Math.abs(totalAmount));
	        
	        return totalAmount;
	    }
}
