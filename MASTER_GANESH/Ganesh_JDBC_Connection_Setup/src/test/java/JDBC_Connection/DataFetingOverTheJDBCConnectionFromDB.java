package JDBC_Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DataFetingOverTheJDBCConnectionFromDB {
	/**
	 * The SYS user is reserved for database administration. Use it only when
	 * required. 
	 * For application-level operations, create and use a dedicated user
	 * account like HR. 
	 * The internal_logon property is Oracle-specific and works
	 * only for administrative users like SYS.
	 */

	static final String JDBC_URL = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
	static final String USERNAME = "hr";
	static final String PASSWORD = "hr";

	@Test
	private void jdbcSetup() {
		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;
		ResultSetMetaData resultSetMetaDta = null;

		String sqlQuery = "select * from gama where first_name='Ganesh'";

		try {
			// Establishing connection to Oracle database
			connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);

			// Creating statement
			statement = connection.createStatement();

			// SQL query to retrieve data
//	              String sqlQuery = "select first_name from employees where manager_id = 114";		

			// Executing SQL query
			resultSet = statement.executeQuery(sqlQuery);

			// Convert ResultSet to List of Maps
			resultSetMetaDta = resultSet.getMetaData();
			int columnCount = resultSetMetaDta.getColumnCount();
			System.out.println("columnCount --> " + columnCount);
			List<Map<String, Object>> resultList = new ArrayList<>();
			while (resultSet.next()) {
				Map<String, Object> row = new LinkedHashMap<>();
				for (int i = 1; i <= columnCount; i++) {
					String columnName = resultSetMetaDta.getColumnName(i);
					Object columnValue = resultSet.getObject(i);
					row.put(columnName, columnValue);
				}
				resultList.add(row);

			}
			System.out.println("resultList " + resultList);
			// Printing the result
			for (Map<String, Object> row : resultList) {
				for (Entry<String, Object> entry : row.entrySet()) {
					System.out.println(entry.getKey() + ": " + entry.getValue());
				}
				System.out.println();
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Closing resources
			try {
				if (resultSet != null)
					resultSet.close();
				if (statement != null)
					statement.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
	
	
	public String getDataFromDB(String key) {
	    String sqlQuery = "SELECT * FROM gama WHERE first_name = ?";
	    String value = null;

	    // Using try-with-resources for resource management
	    try (Connection connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
	         PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
	        
	        // Setting the query parameter
	        preparedStatement.setString(1, "Ganesh");
	        
	        try (ResultSet resultSet = preparedStatement.executeQuery()) {
	            // Check if the result set has data
	            if (resultSet.next()) {
	                Object columnValue = resultSet.getObject(key);
	                if (columnValue != null) {
	                    value = columnValue.toString();
	                }
	            }
	        }
	    } catch (SQLException e) {
	        // Log and rethrow the exception as a custom exception if necessary
	        e.printStackTrace();
	    }

	    return value;
	}
	
	@Test
	private void method() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		String firstName = getDataFromDB("FIRST_NAME");
		driver.findElement(By.id("email")).sendKeys(firstName);

	}

	@Test
	private void testJDBC() throws SQLException {
		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;
		try {
			connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "hr", "hr");
			statement = connection.createStatement();
			String query = "select * from employees ";
			resultSet = statement.executeQuery(query);
			ResultSetMetaData metaData = resultSet.getMetaData();
			int count = metaData.getColumnCount();
			List<Map<String, Object>> listMap = new LinkedList<>();
			while (resultSet.next()) {
				Map<String, Object> map = new LinkedHashMap<String, Object>();
				for (int i = 1; i <= count; i++) {
					String key = metaData.getColumnName(i);
					Object value = resultSet.getObject(i);
					map.put(key, value);
				}
				listMap.add(map);
			}
			for (Map<String, Object> map : listMap) {
				Set<Entry<String, Object>> entrySet = map.entrySet();
				for (Entry<String, Object> entry : entrySet) {

					System.out.print("columnname : " + entry.getKey());
					System.out.print("value : " + entry.getValue());

				}
				System.out.println();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}

		finally {
			if (resultSet != null)
				resultSet.close();
			if (statement != null)
				statement.close();
			if (connection != null)
				connection.close();
		}
	}

}
