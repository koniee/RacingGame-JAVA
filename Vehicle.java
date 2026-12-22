

public abstract class Vehicle {
	
	private String vehicleName;
	private int remaingFuel = 10;
	public abstract double computeConsumptionFactor(Road road);
	
	public double race(Road road, int fuel){
		if (fuel<=remaingFuel){		
			double div = ((double)fuel /(double) road.getKilometers());
			double speed = ((double)div /(double) this.computeConsumptionFactor(road));
			double time = (double)road.getKilometers()/ (double)speed;
			this.remaingFuel-= fuel;
			return time;		
		}
		return 0;
	}
	
	public void refuel(){
		this.remaingFuel += 10;
	}
	
	public String getVehicleName(){
		return vehicleName;
	}

	public void setVehicleName(String vehicleName){
		this.vehicleName = vehicleName;
	}

	public int getRemaingFuel(){
		return remaingFuel;
	}

	public void setRemaingFuel(int remaingFuel){
		this.remaingFuel = remaingFuel;
	}

	public String toString(){
		return "	" + vehicleName + " fuel left: " + remaingFuel ;
	}
}