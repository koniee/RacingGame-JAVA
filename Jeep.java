

public class Jeep extends Vehicle{
	
	public Jeep(){
		this.setVehicleName("Jeep");
	}

	public double computeConsumptionFactor(Road road){
		if(road.getType()==0){
			return road.updateConsumptionFactor(0.25);
		}
		else if(road.getType()==1){
			return road.updateConsumptionFactor(0.03);
		}
		return road.updateConsumptionFactor(0.35);
	}
}