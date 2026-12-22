
public class Car extends Vehicle{

	public Car(){	
		this.setVehicleName("Car");		
	}
	
	public double computeConsumptionFactor(Road road){
		if(road.getType()==0){
			return road.updateConsumptionFactor(0.1);
		}
		else if(road.getType()==1){
			return road.updateConsumptionFactor(0.35);
		}
		return road.updateConsumptionFactor(0.45);
	}
}