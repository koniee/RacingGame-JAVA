

public class RacingGame{

	public static void main(String[] args){
		RaceTrack track = new RaceTrack(10); 
		RaceParticipants participants= new RaceParticipants();
		participants.printVehicles();
		while(!track.reachedEnd()){
			participants.addRaceTrack(track);
			track.printRemainingTrack();
			participants.refuelVehicles();
			participants.printVehicles();
			track.nextSegment();
		}
		System.out.print("The Winner is: "+participants.winnerRacer().toString());
	}
}
