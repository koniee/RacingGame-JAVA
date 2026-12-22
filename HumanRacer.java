

import java.util.Scanner;

public class HumanRacer extends Racer{

	private Scanner sc;

	public HumanRacer(String racerName, Vehicle vehicle){
		super(racerName, vehicle);
	}

	public int getFuel(){	
		sc = new Scanner(System.in); 
		System.out.print("How much fuel do you want to use? ");  
		int fuel= sc.nextInt();  
		return fuel;
	}
}