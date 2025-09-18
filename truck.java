package CCE105_Comision_LabExam;

public class truck {
	
	int plate;
	String name;
	
	
	public truck(int plate, String name) {
		
		this.plate = plate;
		
		this.name = name;
				
	}
	
	@Override
	public String toString() {
		
		return "| ABC" + plate + " | " + name + " |";
		
	}
}
