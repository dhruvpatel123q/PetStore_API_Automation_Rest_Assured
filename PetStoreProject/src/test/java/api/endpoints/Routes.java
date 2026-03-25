package api.endpoints;

/**
 * This class contains the API endpoint routes for the Pet Store application.

Swagger Url :  https://petstore.swagger.io/

Create user	   :  https://petstore.swagger.io/v2/user
Get user by user name :  https://petstore.swagger.io/v2/user/{username}
Update user	   :  https://petstore.swagger.io/v2/user/{username}
Delete user	   :  https://petstore.swagger.io/v2/user/{username}

 */


public class Routes {

	
	
	public static String base_url = "https://petstore.swagger.io/v2";
	
	// User Module
	
	
	public static String post_url = base_url + "/user";               // Create user
	public static String get_url = base_url + "/user/{username}";     // Get user by user name
	public static String update_url = base_url + "/user/{username}";  // Update user
	public static String delete_url = base_url + "/user/{username}";  // Delete user
	
	
	
	
	// Store Module
	
	// Here you will add Store Module Endpoints
	
	// Pet Module
	
	// Here you will add Pet Module Endpoints
	
	
	
	
	
}
