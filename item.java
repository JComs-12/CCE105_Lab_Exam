package CCE105_Comision_LabExam;

class item {

	int id;
	String name;
	int qty;	
	
	public item(int id, String name, int qty) {
	
	this.id = id;
	
	this.name = name;
	
	this.qty = qty;
}
	
	@Override
	
	public String toString() {
		
		return "| C" + id + " | " + name + " |  qty = " + qty + " |";
				
		
	}
	
}
