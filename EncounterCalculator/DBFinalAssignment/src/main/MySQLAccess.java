package main;

import java.sql.Array;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;
import java.util.Vector;

public class MySQLAccess {
	
  private Connection connect = null;
  private Statement statement = null;
  private PreparedStatement preparedStatement = null;
  private ResultSet resultSet = null;

  final private String host = "jdbc:mysql://localhost:3306/encountercalculator";
  final private String user = "root";
  final private String password = "ics311";
  final private String studentName = "Will armstrong";
  final private Date currentDate = new Date();
  
  public void readDataBase() throws Exception {
    try {      
      // Setup the connection with the DB
      connect = DriverManager.getConnection(host, user, password);
      System.out.println("Connection succesful");
      
      // Statements allow to issue SQL queries to the database
      statement = connect.createStatement();
      // Result set get the result of the SQL query
      resultSet = statement
          .executeQuery("select * from charac");
      Vector<Object> characTable = createTable(resultSet);
      displayReport(characTable, 1);
      
      resultSet = statement
              .executeQuery("select CharacterName, CharLevel, CharClass, Health, PartyName from (Charac inner join Party on" + ""
              		+ " Party.PartyID=Charac.PartyID) order by Party.PartyID");
      Vector<Object> characAndParty = createTable(resultSet);
      displayReport(characAndParty, 2);
      
      

      ResultSet result = statement.executeQuery("select PartyName from party");
      Vector<Object> table = createTable(result);
      Scanner keyboard = new Scanner(System.in);
      do {
      System.out.println("Please input One of the following partys to gather info on:");
      for (int i = 2; i < table.size(); i++) {
    	  System.out.println(table.get(i));
      }
      
      String userIn = keyboard.nextLine();
      if(table.contains(userIn)) {
          resultSet = statement
                  .executeQuery("select CharacterName, CharLevel, CharClass, Health, PartyName from"
                		  + "(Charac inner join Party on Party.PartyID=Charac.PartyID) where (Party.PartyName = '"
                		  + userIn +"')  order by Party.PartyID");
          Vector<Object> userReturn = createTable(resultSet);
          displayReport(characAndParty, 3); 
          break;
      }else {
    	  System.out.println("Wrong Input, Please enter the exact string of the party you are looking for");
      }
      }while(true);
      
    } catch (Exception e) {
      throw e;
    } finally {
      close();
    }

  }
  
  private Vector<Object> createTable(ResultSet resultSet) throws SQLException {
	  //creating the output and variables
	int columns = resultSet.getMetaData().getColumnCount(); 
	Vector<Object> returnVec = new Vector<>(0,columns);
	
	//adding the column index value
	returnVec.add(columns);
	for (int i = 1; i <= columns; i++) {
		//create a method of adding the values of the table by looping through the table, i 0 is for the names, use resultSet.get(column ID) and .next?
		returnVec.add(i, resultSet.getMetaData().getColumnLabel(i));
	}
	int rowCount = 1;
	while (resultSet.next()) {
		for (int i = 0; i < columns; i++) {
			int index = (rowCount * columns) + i + 1;
				returnVec.add(index, resultSet.getString(i+1));
		}
		rowCount++;
	}
    return returnVec;
}
		
  public Object[] returnList(ResultSet result) {
	  ArrayList<String> tempList = new ArrayList<String>();
	  int index = 1;
	  try {
		while(result.next()) {
			  tempList.add(result.getObject(index).toString());
			  index++;
		  }
	} catch (SQLException e) {
		e.printStackTrace();
	}finally {
	      //close();
	}
 
	  Object[] tempAr = tempList.toArray();  
	  return tempAr;
  }
  public void displayReport(Vector<Object> table, int repNum) {
	  System.out.println(studentName);
	  System.out.println("Report " + repNum);
	  System.out.println(currentDate);
	  
	  displayTable(table);
	  System.out.println();
  }
  
  public void displayTable(Vector<Object> table) {
	  int columns = (int) table.getFirst();
	  int rows = (table.size() - 1) / columns;
	  int[] space = new int[columns];
	  
	  for (int i = 0; i < rows; i++) {
		for (int j = 0; j < columns; j++) {
			int index = (i * columns) + j + 1;
			if (i == 0) {
				space[j] = findLongestVar(table, columns, (index)) - 5;
				String format = "%-" + findLongestVar(table, columns, (index)) + "s";
				System.out.printf(format, table.get(index).toString());
				//Lower dashes
				if(i == 0 && j == columns-1) {
					System.out.println();
					for (int k = 0; k < columns; k++) {
						for(int l = 0; l < space[k]; l++) {
							System.out.print("-");
						}
						System.out.print("     ");
					}
				}
			}else {
				String format = "%-" + (space[j] + 5) + "s";
				System.out.printf(format, table.get(index).toString());
			}
		}
		System.out.println();
	}
  }
  
  public int findLongestVar(Vector<Object> table, int incr, int start) {
	  int longestLength = 0;
	  for (int i = start; i < table.size(); i +=  incr) {
		  String tempString = table.get(i).toString();
		  if (tempString.length() > longestLength) {
			  longestLength = tempString.length();
		  }
	}
	  
	  return longestLength + 5 ;
  }

  // You need to close the resultSet
  private void close() {
    try {
      if (resultSet != null) {
        resultSet.close();
      }

      if (statement != null) {
        statement.close();
      }

      if (connect != null) {
        connect.close();
      }
    } catch (Exception e) {

    }
  }

}