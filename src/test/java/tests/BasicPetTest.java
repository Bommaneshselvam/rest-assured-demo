package tests;

import clients.PetClient;
import models.Pet;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class BasicPetTest extends TestBase {
    
    @Test
    public void testBasicPetOperations() {
        PetClient client = new PetClient();
        Long petId = 12345L; // Simple fixed ID
        
        System.out.println("=== BASIC PET API TEST ===");
        
        // 1. Create a pet
        System.out.println("\n1. Creating pet...");
        Pet newPet = new Pet(petId, "SimplePet", "available");
        Response createResponse = client.createPet(newPet);
        System.out.println("CREATE Status: " + createResponse.getStatusCode());
        System.out.println("CREATE Response: " + createResponse.getBody().asPrettyString());
        
        // 2. Get the pet
        System.out.println("\n2. Getting pet...");
        Response getResponse = client.getPetById(petId);
        System.out.println("GET Status: " + getResponse.getStatusCode());
        System.out.println("GET Response: " + getResponse.getBody().asPrettyString());
        
        // 3. Update the pet
        System.out.println("\n3. Updating pet...");
        Pet updatedPet = new Pet(petId, "SimplePetUpdated", "sold");
        Response updateResponse = client.updatePet(updatedPet);
        System.out.println("UPDATE Status: " + updateResponse.getStatusCode());
        System.out.println("UPDATE Response: " + updateResponse.getBody().asPrettyString());
        
        // 4. Verify update
        System.out.println("\n4. Verifying update...");
        Response finalGetResponse = client.getPetById(petId);
        System.out.println("FINAL GET Status: " + finalGetResponse.getStatusCode());
        System.out.println("FINAL GET Response: " + finalGetResponse.getBody().asPrettyString());
        
        System.out.println("\n✅ BASIC TEST COMPLETED!");
    }
}
