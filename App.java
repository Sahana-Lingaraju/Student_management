package jdbc.student_management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class App {
  public static void main(String[] args) {
	// TODO Auto-generated method stub
			String url = ("jdbc:postgresql://localhost:5432/user_management");
			String username = "postgres";
			String password = "root";
			
			//Scanner
			Scanner sc = new Scanner(System.in);
			
			try {
				//load the driver
				Class.forName("org.postgresql.Driver");
				
				//Establish connection
				Connection conn = DriverManager.getConnection(url,username,password);
	  
				int choice;
				do {
					System.out.println("Student Management System : Choose an option ");
	                System.out.println("1. Add Student");
	                System.out.println("2. View All Students");
	                System.out.println("3. Update Student");
	                System.out.println("4. Delete Student");
	                System.out.println("5. Search Student by ID");
	                System.out.println("6. Exit");
	                System.out.print("Enter your choice: ");
	                choice = sc.nextInt();
	                
	                switch(choice) {
	                //Create
	                case 1:
	                	System.out.println("Enter Student Name:");
	                	String name = sc.nextLine();
	                	sc.nextLine();
                     
	                	System.out.print("Enter age: ");
                     int age = sc.nextInt();
                     sc.nextLine();
                     
                     System.out.print("Enter course: ");
                     String course = sc.nextLine();
                     
                     String createuser = "INSERT INTO student.details(student_name,student_age,student_course) VALUES(?,?,?)";
                     PreparedStatement pstmt = conn.prepareStatement(createuser);
         			 pstmt.setString(1, "Carter");
         			 pstmt.setInt(2, 25);
         			 pstmt.setString(3, "CSS");
         			
         			 pstmt.executeUpdate();
         			 System.out.println("1 row is inserted");
                     break;
                     
                     
                     //View
	                case 2:
	                	String fetchuser = "SELECT * FROM student.details";
	        			PreparedStatement fetchpstmt = conn.prepareStatement(fetchuser);
	        			ResultSet res = fetchpstmt.executeQuery();
	        			System.out.println("The Students records are:");
	        			while(res.next()) {
	        				System.out.println(res.getString("Student_id") + "|" +
	        								  res.getString("Student_name") + "|" +
	        								  res.getString("Student_age") + "|" +
	        								  res.getString("Student_course"));
	        			}
	        			break;
	        			
	        			//Update
	                case 3:
	                	System.out.println("Enter Student ID to update:");
	                	int updateId = sc.nextInt();
	                	 sc.nextLine();
	                	
	                	System.out.print("Enter new name:");
                     String newName = sc.nextLine();
                     
                     System.out.print("Enter new course:");
                     String newCourse = sc.nextLine();
                     
                     String updateuser = "UPDATE student.details SET student_course=? WHERE student_id = ?";
         			PreparedStatement updatepstmt = conn.prepareStatement(updateuser);
         			updatepstmt.setString(1, "HTML");
         			updatepstmt.setInt(2, 5);
         			
         			
         			updatepstmt.executeUpdate();
         			System.out.println("user updated");
         			break;
         			
         			//Delete
	                case 4:
         			System.out.print("Enter student ID: ");
                    int deleteId = sc.nextInt();
                    
                 	String deleteuser = "DELETE FROM student.details WHERE student_id = ?";
        			    PreparedStatement deletepstmt = conn.prepareStatement(deleteuser);
        			    deletepstmt.setInt(1, 3);
        			    
        			    deletepstmt.executeUpdate();
        			    System.out.println("user deleted");
        			    break;
        			    
        			    //search
	                case 5:
	                	System.out.print("Enter student ID: ");
                     int searchId = sc.nextInt();
         			
                     String searchuser = "SELECT * FROM student.details WHERE student_id = ?";
                     PreparedStatement searchpstmt = conn.prepareStatement(searchuser);
                     searchpstmt.setInt(1, 1);
                     ResultSet res1 = searchpstmt.executeQuery();
                     if (res1.next()) {
                         System.out.println("ID: " + res1.getInt("student_id"));
                         System.out.println("Name: " + res1.getString("student_name"));
                         System.out.println("Age: " + res1.getInt("student_age"));
                         System.out.println("Course: " + res1.getString("student_course"));
                     } else {
                         System.out.println("Student not found!");
                     }
                     break;
                     
                     //exit
	                case 6:
	                	System.out.println("EXIT");
	                	break;
                     
                     
	                }
	                
				}while(choice !=6);
				
				//connection close
				conn.close();
				sc.close();
				
				
				
			}catch(Exception e) {
				System.out.println("Error" + e.getMessage());
			}
  }
}
  
