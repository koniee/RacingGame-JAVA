

import java.util.concurrent.ThreadLocalRandom;

public class RaceTrack{

	private Road[] raceParts;
	
	public RaceTrack(int size){
		
		raceParts =new Road[size];
		
		for (int i=0; i<size; i++){
			int type = ThreadLocalRandom.current().nextInt(0, 3);
			int klm =ThreadLocalRandom.current().nextInt(50, 100);
			if (type==0){
				raceParts[i] = new Road(klm);
			}
			else if (type==1){
				raceParts[i] = new DirtRoad(klm);
			}
			else if (type==2){
				raceParts[i] = new RockyRoad(klm);
			}
		}		
	}
	
	public Road nextSegment(){
		if (raceParts.length>1){
			for(int r=1; r<raceParts.length;r++){
				raceParts[r-1] = raceParts[r];
			}
			raceParts[raceParts.length-1]=null;
		}
		System.out.println("Next Segment:");
		System.out.println(raceParts[0]);
		return raceParts[0];		
	}
	
	public boolean reachedEnd(){
		if (raceParts[0]==null){
			return true;
		}
		return false;
	}
	
	public void printRemainingTrack(){
		for (int i=0; i<raceParts.length; i++){
			if(raceParts[i]!=null){
				System.out.println(raceParts[i].toString());
			}						
		}
	}
	
	public Road[] getRaceParts(){
		return raceParts;
	}

	public void setRaceParts(Road[] raceParts){
		this.raceParts = raceParts;
	}

	public static void main(String[] args){
		RaceTrack myTrack = new RaceTrack(10);
	}
}