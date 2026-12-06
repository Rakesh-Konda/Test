

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Person;


@WebServlet("/GetAllUsers")
public class GetAllUsers extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		try {
			
			
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Rock", "root", "root");
	    	
	        String query = "select * from person";
	        
	        PreparedStatement preparedStatement=conn.prepareStatement(query);
	        
	     
	       ResultSet resultSet= preparedStatement.executeQuery();
	       
	       ArrayList<Person> arrayList= new ArrayList();
	       
	       while(resultSet.next()) {
	    	  Person person= new Person();
	    	  person.setName(resultSet.getString(1));
	    	  person.setAge(resultSet.getInt(2));
	    	  person.setPassword(resultSet.getString(3));
	    	  
	    	  arrayList.add(person);
	       }
	        request.setAttribute("List", arrayList);
	       RequestDispatcher requestDispatcher=request.getRequestDispatcher("ShowData.jsp");
	       requestDispatcher.forward(request, response);
	      
	        preparedStatement.close();
	        conn.close();
			
		} catch (ClassNotFoundException | SQLException e) {
		
			e.printStackTrace(); //Trace

			//Editing for checking pull request
		}
		
	}

}
