/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Data;


import java.sql.DriverManager;
import java.util.ArrayList;

import Business.Student;

import com.mysql.jdbc.Connection;
import com.mysql.jdbc.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import static jdk.nashorn.internal.runtime.Debug.id;

/**
*
* @author Marshall
*/
public class StudentDAO {
                 
java.sql.Connection connection = null;
PreparedStatement statmnt = null;
ResultSet resultSet = null;

                public static void getConnection() throws ClassNotFoundException, SQLException{
                                  Class.forName("com.mysql.jdbc.Driver"); 
      System.out.println("Driver loaded"); 
      
                    try ( // Establish a connection
                            java.sql.Connection connection = DriverManager.getConnection 
                 ("jdbc:mysql://localhost/javabook?autoReconnect=true&useSSL=false","scott","tiger")) {
                        System.out.println("Database connected");
                        // Create a statement
                        java.sql.Statement statement = connection.createStatement();
                        // Execute a statement
                        ResultSet resultSet = statement.executeQuery
                ("select*  from Student");
                        // Iterate through the result and print the State names
                        while (resultSet.next()) {
                            System.out.println(resultSet.getString(1) + "\t" + resultSet.getString(2) + "\t" + resultSet.getString(3));
                        }
                        // Close the connection
                    } 

                }
    private String id;

    public boolean insertStudent(Student aStudent) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    
    
    
    
    
    
    
    public String deleteStudent(String stuId) {
    
    try {
			String queryString = "DELETE stuId FROM Student ";
			//connection = getConnection();
			statmnt = connection.prepareStatement(queryString);
			statmnt.setString(1,  id);
			statmnt.executeUpdate();
			System.out.println("Data deleted Successfully");
		} catch (SQLException e) {
		} finally {
			try {
				if (statmnt != null)
					statmnt.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
			} catch (Exception e) {
			}

		}
 return stuId;
    }

    /**
     *
     * @param aStudent
     * @return
     */
    public Student updateStudent(Student aStudent) {

		try {
			String queryString = "UPDATE Student    String firstName,char mi, String lastName,String phone,String birthDate, String street,String zip ,String deptld   ";
			//connection = getConnection();
			statmnt = connection.prepareStatement(queryString);
			statmnt.setString(1, aStudent.getFirstName());
			statmnt.setString(2, aStudent.getId());
			statmnt.executeUpdate();
			System.out.println("Table Updated Successfully");
		} catch (SQLException e) {
		} finally {
			try {
				if (statmnt != null)
					statmnt.close();
				if (connection != null)
					connection.close();
			}
			catch (SQLException e) {
			} catch (Exception e) {
			}
		}
	 
    return aStudent; 
}   

    public Student findStudent(String stuId) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public ArrayList selectStudents(String search_stuId) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}