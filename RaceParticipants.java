
import java.util.Arrays;
import java.util.Scanner;

public class RaceParticipants{

	private Racer[] racers;
	private Scanner sc;
	
	public RaceParticipants(){
		racers = new Racer[4];
		Vehicle motorbikeComputer = new Motorbike();		
		racers[0]= new Racer("Computer 1 ",motorbikeComputer);
		Vehicle carComputer = new Car();
		racers[1]= new Racer("Computer 2 ",carComputer);
		Vehicle jeepComputer = new Jeep();
		racers[2]= new Racer("Computer 3 ",jeepComputer);
		sc = new Scanner(System.in); 
		System.out.print("What kind of vehicle do you want? (1: Motorbike,2:Car,3:Jeep) ");  
		int vehicleType= sc.nextInt(); 
		if(vehicleType==1){
			Vehicle motorbikeHuman = new Motorbike();
			racers[3]= new HumanRacer("Human ",motorbikeHuman);
		}
		else if(vehicleType==2){
			Vehicle carHuman = new Car();
			racers[3]= new HumanRacer("Human ",carHuman);
		}
		else if(vehicleType==3){
			Vehicle jeepHuman = new Jeep();
			racers[3]= new HumanRacer("Human ",jeepHuman);
		}
		else{
			System.out.println("That type of vehicle doesn't exist, try again. ");
		}	
	}
	
	public RaceTrack addRaceTrack(RaceTrack track){
		Road racePart=track.getRaceParts()[0];
		racers[0].race(racePart);
		racers[1].race(racePart);
		racers[2].race(racePart);
		racers[3].race(racePart);
		return track;
	}
	
	public void refuelVehicles(){
		racers[0].refuel();
		racers[1].refuel();
		racers[2].refuel();
		racers[3].refuel();
	}
	
	public Racer printVehicles(){
		double[] time = new double[4];
		Racer[] racersSorted = new Racer[4];
		if (racers[0].getTotalTime()!=0 &&racers[1].getTotalTime()!=0 &&racers[2].getTotalTime()!=0 &&racers[3].getTotalTime()!=0 ){
			time[0] = racers[0].getTotalTime();
			time[1] = racers[1].getTotalTime();
			time[2] = racers[2].getTotalTime();
			time[3] = racers[3].getTotalTime();
			Arrays.sort(time);
			for (int t = 0; t < 4; t++){
				for (int r = 0; r < 4; r++){
					if (time[t] == racers[r].getTotalTime()){
						racersSorted[t] = racers[r];
					}
				}
			}
			System.out.println(racersSorted[0].toString());
			System.out.println(racersSorted[1].toString());
			System.out.println(racersSorted[2].toString());
			System.out.println(racersSorted[3].toString());
			return racersSorted[0];
		}
		else{
			System.out.println(racers[0].toString());
			System.out.println(racers[1].toString());
			System.out.println(racers[2].toString());
			System.out.println(racers[3].toString());
			return racers[0];
		}
	}
	
	public Racer winnerRacer(){
		return this.printVehicles();
	}
}