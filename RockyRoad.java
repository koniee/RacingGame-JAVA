
import java.util.concurrent.ThreadLocalRandom;

public class RockyRoad extends Road{

	private double rainLevel;
	
	public RockyRoad(int kilometers) {
		super(kilometers);
		this.setRoadTypeName("rocky"); 
		this.rainLevel =ThreadLocalRandom.current().nextInt(0, 3);
	}
	
	public double updateConsumptionFactor(int consumptionFactor){
		if (rainLevel==2){
			return super.updateConsumptionFactor(consumptionFactor)*1.2;
		}
		else if (rainLevel==1){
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
		return 2;
	}
}