

import java.util.Random;

public class Road{
	
	private int kilometers;
	private boolean hasTurns;
	private String roadTypeName;
	
	public Road(int kilometers){
		Random rd = new Random();
		this.hasTurns = rd.nextBoolean();
		this.kilometers = kilometers;
		this.roadTypeName = "paved";
	}
	
	public double updateConsumptionFactor(double consumptionFactor){
		if(hasTurns){
			return consumptionFactor * 1.1;
		}
		return consumptionFactor;
	}
	
	public int getType(){
		return 0;
	}
	
	public String getRoadTypeName(){
		return roadTypeName;
	}
	
	public void setRoadTypeName(String roadTypeName){
		this.roadTypeName = roadTypeName;
	}
	
	public int getKilometers(){
		return kilometers;
	}
	
	public void setKilometers(int kilometers){
		this.kilometers=kilometers;
	}
	
	public String toString(){
		if(hasTurns){
			return "("+kilometers+"klm of"+roadTypeName+"road with turns";
		}
		return "("+kilometers+"klm of"+roadTypeName+"road with turns";
	}
}