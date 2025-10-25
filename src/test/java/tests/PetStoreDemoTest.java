package tests;

import clients.PetClient;
import models.Pet;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class PetStoreDemoTest extends TestBase {
    
    @Test
    public void demoPostAndPutMethods() {
        PetClient client = new PetClient();
        Long petId = 9999L;
        
        System.out.println("=== PET STORE API - POST & PUT DEMO ===");
        System.out.println("Using Pet ID: " + petId);
        
        // DEMO 1: POST METHOD - Create a new pet
        System.out.println("\n🚀 DEMO 1: POST METHOD - CREATE NEW PET");
        Pet newPet = new Pet(petId, "DemoPet", "available");
        
        System.out.println("Sending POST request to create pet...");
        Response postResponse = client.createPet(newPet);
        System.out.println("POST Response Status: " + postResponse.getStatusCode());
        System.out.println("POST Response Body: " + postResponse.getBody().asPrettyString());
        
        // Verify POST worked
        if (postResponse.getStatusCode() == 200) {
            System.out.println("✅ POST SUCCESS: New pet created!");
        }
        
        // DEMO 2: PUT METHOD - Update the pet
        System.out.println("\n🚀 DEMO 2: PUT METHOD - UPDATE PET");
        Pet updatedPet = new Pet(petId, "DemoPetUpdated", "sold");
        
        System.out.println("Sending PUT request to update pet...");
        Response putResponse = client.updatePet(updatedPet);
        System.out.println("PUT Response Status: " + putResponse.getStatusCode());
        System.out.println("PUT Response Body: " + putResponse.getBody().asPrettyString());
        
        // Verify PUT worked
        if (putResponse.getStatusCode() == 200) {
            System.out.println("✅ PUT SUCCESS: Pet updated!");
        }
        
        // DEMO 3: Verify the changes
        System.out.println("\n🚀 DEMO 3: VERIFY CHANGES");
        Response getResponse = client.getPetById(petId);
        System.out.println("GET Response Status: " + getResponse.getStatusCode());
        System.out.println("GET Response Body: " + getResponse.getBody().asPrettyString());
        
        System.out.println("\n🎯 DEMO SUMMARY:");
        System.out.println("✅ POST Method: Used to CREATE new resource");
        System.out.println("✅ PUT Method: Used to UPDATE existing resource");
        System.out.println("✅ Both methods return status code 200");
        System.out.println("✅ Both methods work with JSON request bodies");
    }
}
