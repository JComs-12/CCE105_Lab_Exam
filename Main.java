package CCE105_Comision_LabExam;

import java.util.ArrayDeque;
import java.util.Scanner;

public class Main {
public static Scanner sc = new Scanner(System.in);	
public static ArrayDeque<item> itemstack = new ArrayDeque<>();
public static ArrayDeque<truck> truckqueue = new ArrayDeque<>();
public static void main(String args[]) {
	
	
	boolean access = true;
	
	while(access) {
		
		System.out.println("");
		System.out.println("__________________________________________");
		System.out.println("====== Warehouse Loading System =======");
		System.out.println("\n"
				+ "[1]Store item (push) "
				+ "\n[2]View Warehouse stack "
				+ "\n[3]Register Arriving Truck (enqueue) "
				+ "\n[4]View waiting Trucks "
				+ "\n[5]Load next Truck (pop item + poll truck) "
				+ "\n[0]Exit");
		System.out.println("__________________________________________");
		System.out.print("Choose: ");
		int ch = sc.nextInt();
		
		
		switch (ch) {
		
		case 1:
			
			store();
			
			break;
			
		case 2:
			
			view();
			
			break;
			
		case 3:
			
			register();
			
			break;
			
		case 4:
			
			vregister();
			
			break;
			
		case 5:
			
			load();
			
			break;
			
		case 0:
			System.out.println("__________________________________________");
			System.out.println("Closing System...");
			System.out.println("Thank you!!");
			System.out.println("Ma'am maluoy ka. Papasari ko Ma'am   :'(");
			sc.close();
		
		default:
			System.out.println("__________________________________________");
			System.out.println("Invalid choice! Please select a number (e.g., [1], [2]).");
		}
		
	}
	
		
	}


	

	public static void store() {
		
		
		try {
		System.out.println("__________________________________________");
		System.out.print("Enter ID: ");
		int id = sc.nextInt();
		System.out.println("");
		
		System.out.print("Enter Item: ");
		String nme = sc.next();
		
		
		System.out.println("");
		System.out.print("Enter Quantity: ");
		int qty = sc.nextInt();
		
		item itm = new item(id, nme, qty);
		itemstack.push(itm);
		
		System.out.println("__________________________________________");
		System.out.println(id + " | " + nme + " | " + qty + " | is successfully added!");
		
		
		
		}catch (Exception e) {
			System.out.println("___________________________________________");
			System.out.println("Error!!");
			
		}
		
		
	}
	
	
	public static void view() {
		
		if (itemstack.isEmpty()) {
			System.out.println("___________________________________________");
			System.out.println("Please add first...");
			
			
		}else {
			
			System.out.println("");
			System.out.println("___________________________________________");
			System.out.println("TOP ->");
			System.out.println("----------------------");
			
			for (item items : itemstack) {
				
				System.out.println(items);
				
			}
			System.out.println("----------------------");
			System.out.println("<- BOTTOM");
			System.out.println("___________________________________________");
			
		}
		
	}
	
	

	public static void register() {
		
		System.out.println("___________________________________________");
		System.out.print("Enter Truck Plate: ");
		int plte = sc.nextInt();
		System.out.println("");
		
		System.out.print("Enter Driver's name: ");
		String nme = sc.next();
		
		System.out.println("");
		
		truck trck = new truck (plte, nme);
		truckqueue.add(trck);
		
		System.out.println("___________________________________________");
		System.out.println("------------------------------------------");
		System.out.println("Truck Plate: " + plte);
		System.out.println("");
		System.out.println("Driver name: " + nme);
		System.out.println("");
		System.out.println("Registered: " + trck);
		System.out.println("------------------------------------------");

		
	}
	
	
	
	public static void vregister() {
		
		if(truckqueue.isEmpty()) {
			System.out.println("___________________________________________");
			System.out.println("This containe is empty...");
			
		}else {
			
			System.out.println("");
			System.out.println("___________________________________________");
			System.out.println("FRONT ->");
			System.out.println("------------------------------------------");
			
			for (truck trck : truckqueue) {
				
				System.out.println(trck);
				
			}
			System.out.println("------------------------------------------");
			System.out.println("<- REAR");
			System.out.println("___________________________________________");
			
		}
		
		
		
	}
	
	
	public static void load () {
		
		if (itemstack.isEmpty() && truckqueue.isEmpty()) {
			System.out.println("___________________________________________");
			System.out.println("These conatiners are empty....");

			
		}else {
			
			item itm = itemstack.pop();
			truck trck = truckqueue.poll();
			
			System.out.println("___________________________________________");
			System.out.println("Loaded: " + itm + " -> " + trck);
			System.out.println("Remaining items in warehouse: " + itemstack.size());
			System.out.println("Remaining truck waiting: " + truckqueue.size());
			System.out.println("___________________________________________");

			
		}
		
	}
























}
