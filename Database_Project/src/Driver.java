//package project 520

import java.io.*;
import java.util.Scanner;
import java.sql.*;

public class Driver {


    public static void main(String[] args) throws SQLException, IOException
	{
    	//connect to database server	
                try
		{
			Class.forName("oracle.jdbc.driver.OracleDriver"); //Load the Oracle JDBC driver
		}
		catch(ClassNotFoundException e)
		{
			System.out.println("Could not load the driver");
		}
		try //connect to oracle and validate the user and passwd
		{
			String Oracleuser,Oraclepass;
			String url="jdbc:oracle:thin:@10.251.216.48:1521:xe";
			Connection conn = DriverManager.getConnection(url,"c##testt","t123456");//connect oracle

		    //print menu
			Scanner scan = new Scanner(System.in);
			SQLCommands SQL = new SQLCommands();
			int command;
			String input;
	        boolean keepGoing = true;
	        while (keepGoing == true)
	        {
	            printmenu();
	            input = scan.nextLine();
	            command = Integer.parseInt(input);
				
				switch(command)
				{
					case 1: SQL.add_supplier(conn, scan); break;
					case 2: SQL.delete_supplier(conn, scan); break;
					case 3: SQL.show_suppliers(conn); break;
					case 4: SQL.add_part(conn, scan); break;
					case 5: SQL.delete_part(conn, scan); break;
					case 6: SQL.show_parts(conn); break;
					case 7: SQL.add_catalog(conn, scan); break;
					case 8: SQL.show_catalog(conn); break;
					case 9: SQL.update_cost(conn, scan); break;
					case 10: SQL.view_supplier(conn, scan); break;
					case 11: SQL.cheapest(conn, scan); break;
					case 0: 
						System.out.println("The Session has been ended, Thank you!");
	               	    keepGoing = false;
	               	    conn.close(); //close database connection   
						break;
				}    		            			
		    }
		}
		catch (SQLException ex)
		{
			System.out.println("An error occurred when connecting to the database server.");
			ex.printStackTrace();
		}				
  }
    public static void printmenu()
    {
    		System.out.println();
    		System.out.println("*********************************************************************");
	      	System.out.println("");
	      	System.out.println("***                                                               ***");
	      	System.out.println("");
	      	System.out.println("***              Parts Supplier Management System            ***");
	      	System.out.println("");
	      	System.out.println("***                                                               ***");
	      	System.out.println("");
	      	System.out.println("*********************************************************************");
	      	System.out.println("1.  Add a new supplier");
	      	System.out.println("2.  Remove a supplier");
	      	System.out.println("3.  Show all suppliers");
	      	System.out.println("4.  Add a new part");
	      	System.out.println("5.  Remove a part");
	      	System.out.println("6.  Show all parts");
	      	System.out.println("7.  Add a new catalog");
	      	System.out.println("8.  Show all catalogs");
	      	System.out.println("9.  Update the cost of a catalog");
	      	System.out.println("10. View part supplier data");
	      	System.out.println("11. Find the cheapest supplier");
	      	System.out.println("0.  Quit ");
	      	System.out.println();
	      	
	      	System.out.println("Please choose an option");
    }
}


