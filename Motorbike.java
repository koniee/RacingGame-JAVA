

public class Motorbike extends Vehicle{
	
	public Motorbike(){
		this.setVehicleName("Motorbike");		
	}	
	
	public double computeConsumptionFactor(Road road){
		if(road.getType()==0){
			return road.updateConsumptionFactor(0.05);
		}
		else if(road.getType()==1){
			return road.updateConsumptionFactor(0.4);
		}
		return road.updateConsumptionFactor(0.5);
	}
}