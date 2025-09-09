//package project520;

import java.io.*;
import java.sql.*;
import java.util.Scanner;

public class SQLCommands {

	//Method that adds a new supplier 
	public void add_supplier(Connection conn, Scanner keyboard) throws SQLException, IOException
	{
		Statement st = conn.createStatement();
		System.out.println("Add a supplier");
		System.out.println("Please input supplier id: ");
		String supplierCode = keyboard.nextLine().toUpperCase().trim();
		System.out.println("Please input supplier name: ");
		String supplierName = keyboard.nextLine().trim();
		System.out.println("Please input supplier phone number: ");
		String supplierPhone = keyboard.nextLine().trim();
		String query = "select sid from Suppliers Where sid = '" + supplierCode + "'";
		ResultSet rs = st.executeQuery(query);
		if (rs.next()) 
		{
			System.out.println("Supplier already exists");
			return;
		}
		query = "Insert into Suppliers (sid, sname, phone) values ('" + supplierCode + "', '" + supplierName + "', '" + supplierPhone + "')";
		try 
		{
			st.executeUpdate(query);
		} 
		catch (SQLException e) 
		{
			System.out.println("Message: " + e.getMessage());

		}
		rs.close();
		st.close();
		System.out.println("A new supplier has been added.");
	}
	//Method to show suppliers. Not necessary but useful to help test the application
	public void show_suppliers(Connection conn) throws SQLException, IOException
	{
		try
		(
				Statement st = conn.createStatement();

				)
		{
			String query = "select * from Suppliers";
			ResultSet rs = st.executeQuery(query);
			while (rs.next()) 
			{
				String sid = rs.getString("sid");
				String sname = rs.getString("sname");
				String phone = rs.getString("phone");
				System.out.println("Sid: " + sid + "\tName: " + sname + "\tPhone: " + phone);
			}
			rs.close();
			st.close();
		}
		catch (SQLException e) 
		{
			System.out.println("Message: " + e.getMessage());

		}
	}
	//Method to delete suppliers 
	public void delete_supplier(Connection conn, Scanner keyboard) throws SQLException, IOException
	{
		Statement st = conn.createStatement();
		System.out.println("Delete a supplier");
		System.out.println("Please input supplier id to delete: ");
		String supplierCode = keyboard.nextLine().toUpperCase().trim();

		// Check if the supplier exists
		String query = "select sid from Suppliers where sid = '" + supplierCode + "'";
		ResultSet rs = st.executeQuery(query);
		if (!rs.next()) 
		{
			System.out.println("Supplier not found.");
			rs.close();
			st.close();
			return;
		}
		rs.close();

		// Delete from Catalog first
		query = "delete from Catalog where sid = '" + supplierCode + "'";
		try {
			st.executeUpdate(query);
		} catch (SQLException e) {
			System.out.println("Error deleting from Catalog: " + e.getMessage());
			st.close();
			return;
		}

		//Delete from Suppliers
		query = "delete from Suppliers where sid = '" + supplierCode + "'";
		try {
			st.executeUpdate(query);
			System.out.println("Supplier deleted successfully.");
		} catch (SQLException e) {
			System.out.println("Error deleting supplier: " + e.getMessage());
		}

		st.close();
	}
	//Method to add a new part
	public void add_part(Connection conn, Scanner keyboard) throws SQLException, IOException {

		Statement st = conn.createStatement();
		System.out.println("Add a part");
		System.out.println("Please input part id: ");
		String partCode = keyboard.nextLine().toUpperCase().trim();
		System.out.println("Please input part name: ");
		String partName = keyboard.nextLine().trim();
		System.out.println("Please input part manufacturer: ");
		String manufacturer = keyboard.nextLine().trim();
		String query = "select pid from Parts Where pid = '" + partCode + "'";
		ResultSet rs = st.executeQuery(query);

		if (rs.next()) 
		{
			System.out.println("Part already exists");
			return;
		}
		query = "Insert into Parts (pid, pname, manufacturer) values ('" + partCode + "', '" + partName + "', '" + manufacturer + "')";
		try
		{
			st.executeUpdate(query);
		} 
		catch (SQLException e) 
		{
			System.out.println("Message: " + e.getMessage());

		}
		rs.close();
		st.close();
		System.out.println("A new part has been added.");
	}


	//Method to delete a part 
	public void delete_part(Connection conn, Scanner keyboard) throws SQLException, IOException{

		Statement st = conn.createStatement();
		System.out.println("Delete a part");
		System.out.println("Please input part id to delete: ");
		String partCode = keyboard.nextLine().toUpperCase().trim();

		// Check if the part exists
		String query = "select pid from Parts where pid = '" + partCode + "'";
		ResultSet rs = st.executeQuery(query);
		if (!rs.next()) 
		{
			System.out.println("Part not found.");
			rs.close();
			st.close();
			return;
		}
		rs.close();

		// Delete from Catalog first
		query = "delete from Catalog where pid = '" + partCode + "'";
		try {
			st.executeUpdate(query);
		} catch (SQLException e) {
			System.out.println("Error deleting from Catalog: " + e.getMessage());
			st.close();
			return;
		}

		//Delete from Parts
		query = "delete from Parts where pid = '" + partCode + "'";
		try {
			st.executeUpdate(query);
			System.out.println("Part deleted successfully.");
		} catch (SQLException e) {
			System.out.println("Error deleting part: " + e.getMessage());
		}

		st.close();
	}

	//Method to show parts
	public void show_parts(Connection conn) throws SQLException, IOException
	{
		try(Statement st = conn.createStatement();)
		{
			String query = "select * from Parts";
			ResultSet rs = st.executeQuery(query);
			while (rs.next())
			{
				String pid = rs.getString("pid");
				String pname = rs.getString("pname");
				String manufacturer = rs.getString("manufacturer");
				System.out.println("Pid: " + pid + "\tName: " + pname + "\tManufacturer: " + manufacturer);
			}
			rs.close();
			st.close();
		}
		catch (SQLException e)
		{
			System.out.println("Message: " + e.getMessage());

		}
	}
	//Method that adds a new catalog by using existing sid and pid
	public void add_catalog(Connection conn, Scanner keyboard) throws SQLException, IOException
	{
		Statement st = conn.createStatement();

		System.out.println("Add a catalog entry: ");
		System.out.print("Enter supplier ID: ");
		String sid = keyboard.nextLine().trim().toUpperCase();
		System.out.print("Enter part ID: ");
		String pid = keyboard.nextLine().trim().toUpperCase();
		System.out.print("Enter cost: ");
		String partCost = keyboard.nextLine().trim();

		double cost;
		try {
			cost = Double.parseDouble(partCost);
		} 
		catch (NumberFormatException e) {
			System.out.println("Invalid cost.");
			st.close();
			return;
		}

		// Checks to see if supplier exists
		String query = "SELECT sid FROM Suppliers WHERE sid = '" + sid + "'";
		ResultSet rs = st.executeQuery(query);
		if (!rs.next()) {
			System.out.println("Supplier does not exist.");
			rs.close();
			st.close();
			return;
		}
		rs.close();

		// Check to see if part exists
		String query2 = "SELECT pid FROM Parts WHERE pid = '" + pid + "'";
		rs = st.executeQuery(query2);
		if (!rs.next()) {
			System.out.println("Part does not exist.");
			rs.close();
			st.close();
			return;
		}
		rs.close();

		// Check to see if the catalog already exists 
		String query3 = "SELECT * FROM Catalog WHERE sid = '" + sid + "' AND pid = '" + pid + "'";
		rs = st.executeQuery(query3);
		if (rs.next()) {
			System.out.println("Catalog already exists.");
			rs.close();
			st.close();
			return;
		}
		rs.close();

		//Create new catalog entry
		String insertQuery = "INSERT INTO Catalog (sid, pid, cost) VALUES ('" + sid + "', '" + pid + "', " + cost + ")";
		try {
			st.executeUpdate(insertQuery);
			System.out.println("Catalog entry has been added.");
		} catch (SQLException e) {
			System.out.println("Error: " + e.getMessage());
		}

		st.close();
	}
	//Method that shows all current catalog items
	public void show_catalog(Connection conn)throws SQLException, IOException {
		try
		(
				Statement st = conn.createStatement();

				)
		{
			String query = "select * from Catalog";
			ResultSet rs = st.executeQuery(query);
			while (rs.next()) 
			{
				String sid = rs.getString("sid");
				String pid = rs.getString("pid");
				String cost = rs.getString("cost");
				System.out.println("Sid: " + sid + "\tPid: " + pid + "\tCost: " + cost);
			}
			rs.close();
			st.close();
		}
		catch (SQLException e) 
		{
			System.out.println("Message: " + e.getMessage());

		}
	}
	
	//Method that updates cost of an existing part 
	public void update_cost(Connection conn, Scanner keyboard)throws SQLException, IOException{

		//Asks user to enter sid and pid from catalog
		Statement st = conn.createStatement();
		System.out.println("Update the cost of a catalog entry: ");
		System.out.print("Enter supplier ID (must be a pre-existing catalog entry): ");
		String sid = keyboard.nextLine().trim().toUpperCase();
		System.out.print("Enter part ID: ");
		String pid = keyboard.nextLine().trim().toUpperCase();


		//Check to make sure that the catalog exists 
		String check = "select * from Catalog where sid= '"+sid+"'AND pid= '"+pid+"'";
		ResultSet rs = st.executeQuery(check);
		if (!rs.next()) {
			System.out.println("This catalog does not exist.");
			rs.close();
			st.close();
			return;
		}
		rs.close();

		//Prompts user to input the new cost value

		System.out.print("Enter the new cost: ");
		String cost = keyboard.nextLine().trim();

		double newCost;
		try {
			newCost = Double.parseDouble(cost);
		}
		catch (NumberFormatException e) {
			System.out.println("Invalid cost.");
			st.close();
			return;
		}

		String updateCost = "Update Catalog set cost="+newCost+"Where sid='" + sid + "'AND pid='" + pid + "'";
		try {
			st.executeUpdate(updateCost);
			System.out.println("Catalog entry has been added.");
		} 
		catch (SQLException e) {
			System.out.println("Error: " + e.getMessage());
		}
		st.close();
	}


	//Returns supplier information for a part
	public void view_supplier(Connection conn, Scanner keyboard)throws SQLException, IOException{

		Statement st = conn.createStatement();	
		System.out.println("View supplier information for a given part");
		System.out.println("Enter the pid for the desired part: ");
		String pid = keyboard.nextLine().trim().toUpperCase();
		String query ="select s.sid, s.sname, s.phone, c.cost from Suppliers s, Catalog c where s.sid = c.sid AND c.pid='"+pid+"'";


		try {
			ResultSet rs = st.executeQuery(query);
			boolean found = false;
			while (rs.next()) {
				found = true;
				String sid = rs.getString("sid");
				String sname = rs.getString("sname");
				String phone = rs.getString("phone");
				double cost = rs.getDouble("cost");
				System.out.println("Supplier ID: " + sid + "Name: " + sname + "Phone: " + phone + "Cost: $" + cost);
			}

			if (!found) {
				System.out.println("No suppliers found for part ID: " + pid);
			}

			rs.close();
			st.close();
		} catch (SQLException e) {
			System.out.println("Error retrieving suppliers: " + e.getMessage());
		}
	}

	//Method that returns the cheapest supplier 
	public void cheapest(Connection conn, Scanner keyboard)throws SQLException, IOException{
		Statement st = conn.createStatement();	
		System.out.println("Find the cheapest supplier for a given part");
		System.out.println("Enter the pid for the desired part: ");
		String pid = keyboard.nextLine().trim().toUpperCase();
		
		String query ="select s.sid, s.sname, s.phone, c.cost from Suppliers s, Catalog c "
				+ "where s.sid = c.sid AND c.pid='"+pid+"' "
						+ "AND c.cost= (select min(cost) from catalog where pid='"+pid+"')";
		try {
			ResultSet rs = st.executeQuery(query);
			boolean found = false;
			while (rs.next()) {
				found = true;
				String sname = rs.getString("sname");
				String phone = rs.getString("phone");
				double cost = rs.getDouble("cost");

				System.out.println("Cheapest supplier for part " + pid + ":");
				System.out.println("Name: " + sname + "Phone: " + phone + "Cost: $" + cost);
				}
			if (!found) {
				System.out.println("No suppliers found for the given Part ID: " + pid);
				}

			rs.close();
			st.close();
			} 
		catch (SQLException e) {
			System.out.println("Error: " + e.getMessage());
			}
		}


	}






