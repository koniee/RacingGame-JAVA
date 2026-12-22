
import java.util.concurrent.ThreadLocalRandom;

public class DirtRoad extends Road{

	private double rainLevel;
	
	
	public DirtRoad(int kilometers){
		super(kilometers);
		this.setRoadTypeName("dirt");
		this.rainLevel =ThreadLocalRandom.current().nextDouble(0, 1);
	}
	
	public double updateConsumptionFactor(int consumptionFactor){
		
		if (rainLevel>0.8 && rainLevel<1){
			return super.updateConsumptionFactor(consumptionFactor)*1.2;
		}
		else if (rainLevel>0.5 && rainLevel<0.8){
			return super.updateConsumptionFactor(consumptionFactor)*1.1;
		}
		else{
			return super.updateConsumptionFactor(consumptionFactor);
		}
	}

	public String toString(){
		return super.toString()+ "and rain level " + rainLevel + ")";
	}
	
	public int getType(){
		return 1;	
	}
}