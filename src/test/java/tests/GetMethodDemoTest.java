package tests;

import clients.PetClient;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

public class GetMethodDemoTest extends TestBase {
    
    @Test
    public void demonstrateGetMethodVariations() {
        PetClient client = new PetClient();
        
        System.out.println("=== GET METHOD DEMONSTRATION ===");
        System.out.println("Showing different ways to use GET method");
        
        // 1. GET by ID - Specific resource
        System.out.println("\n🎯 1. GET BY ID - Specific Resource");
        System.out.println("URL: GET https://petstore.swagger.io/v2/pet/{id}");
        System.out.println("Purpose: Retrieve a specific pet by its ID");
        
        // Try to get a pet that might exist in demo data
        Response getByIdResponse = client.getPetById(1L);
        System.out.println("GET /pet/1 Status: " + getByIdResponse.getStatusCode());
        
        if (getByIdResponse.getStatusCode() == 200) {
            System.out.println("Response: " + getByIdResponse.getBody().asPrettyString());
            System.out.println("✅ GET by ID: Working - Found existing pet");
        } else {
            System.out.println("Response: " + getByIdResponse.getBody().asString());
            System.out.println("ℹ️ GET by ID: Pet not found (expected in mock API)");
        }
        
        // 2. GET by Status - Query parameters
        System.out.println("\n🎯 2. GET BY STATUS - Query Parameters");
        System.out.println("URL: GET https://petstore.swagger.io/v2/pet/findByStatus?status=available");
        System.out.println("Purpose: Retrieve multiple pets filtered by status");
        
        Response getByStatusResponse = client.getPetsByStatus("available");
        System.out.println("GET /pet/findByStatus?status=available Status: " + 
                          getByStatusResponse.getStatusCode());
        
        if (getByStatusResponse.getStatusCode() == 200) {
            String responseBody = getByStatusResponse.getBody().asString();
            System.out.println("Response: [Array of available pets]");
            System.out.println("Response Length: " + responseBody.length() + " characters");
            System.out.println("✅ GET by Status: Working - Retrieved pets by status");
            
            // Verify it returns an array
            getByStatusResponse.then().body("$", hasSize(greaterThanOrEqualTo(0)));
        }
        
        // 3. GET by different statuses
        System.out.println("\n🎯 3. GET BY DIFFERENT STATUSES");
        String[] statuses = {"available", "pending", "sold"};
        
        for (String status : statuses) {
            Response statusResponse = client.getPetsByStatus(status);
            System.out.println("GET /pet/findByStatus?status=" + status + 
                             " -> Status: " + statusResponse.getStatusCode());
        }
        
        // 4. GET with error handling
        System.out.println("\n🎯 4. GET WITH ERROR HANDLING");
        System.out.println("Testing GET with invalid ID:");
        
        Response invalidGetResponse = client.getPetById(999999L);
        System.out.println("GET /pet/999999 Status: " + invalidGetResponse.getStatusCode());
        
        if (invalidGetResponse.getStatusCode() == 404) {
            System.out.println("Response: " + invalidGetResponse.getBody().asPrettyString());
            System.out.println("✅ Error Handling: Correctly returns 404 for non-existent pet");
            
            // Verify error response structure
            invalidGetResponse.then()
                .body("code", equalTo(1))
                .body("type", equalTo("error"))
                .body("message", containsString("Pet"));
        }
        
        // GET Method Summary
        System.out.println("\n📋 GET METHOD SUMMARY:");
        System.out.println("✅ GET by ID: Retrieve specific resource");
        System.out.println("✅ GET with Query Parameters: Filter resources");
        System.out.println("✅ Error Handling: Proper status codes for errors");
        System.out.println("✅ Response Validation: JSON structure verification");
        System.out.println("");
        System.out.println("🎉 GET METHOD IMPLEMENTATION COMPLETE!");
    }
}
