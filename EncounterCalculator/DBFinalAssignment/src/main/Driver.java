package main;

public class Driver {
	public static void main(String args[]) {
		
		try {
			MySQLAccess data = new MySQLAccess();
			data.readDataBase();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		
	}
}
