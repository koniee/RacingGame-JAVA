

public class Racer{

	private String racerName;
	private Vehicle vehicle;
	private double totalTime;
		
	public Racer(String racerName, Vehicle vehicle){	
		this.racerName=racerName;
		this.vehicle=vehicle;
	}
	
	public int getFuel(){
		return vehicle.getRemaingFuel();
	}
	
	public void race(Road road){
		this.totalTime += (double) vehicle.race(road, this.getFuel());
	}
	
	public void refuel(){
		vehicle.refuel();
	}

	public String toString(){
		return this.racerName + " (" + this.totalTime + ") "+"\n" + this.vehicle.toString() ;
	}

	public String getRacerName(){
		return racerName;
	}

	public void setRacerName(String racerName){
		this.racerName = racerName;
	}

	public Vehicle getVehicle(){
		return vehicle;
	}

	public void setVehicle(Vehicle vehicle){
		this.vehicle = vehicle;
	}

	public double getTotalTime(){
		return totalTime;
	}

	public void setTotalTime(double totalTime){
		this.totalTime = totalTime;
	}
}