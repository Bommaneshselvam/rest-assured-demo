package tests;

import clients.PetClient;
import models.Pet;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestDataGenerator;
import static org.hamcrest.Matchers.*;

public class PetAPITests extends TestBase {
    
    private PetClient petClient;
    private Long testPetId;
    
    @BeforeClass
    public void setupTest() {
        petClient = new PetClient();
        testPetId = System.currentTimeMillis(); // Unique ID for each test run
    }
    
    @Test(priority = 1)
    public void testCreateNewPet() {
        System.out.println("=== TEST 1: CREATE NEW PET ===");
        
        // Create pet object
        Pet newPet = TestDataGenerator.createPet(testPetId, "available");
        
        System.out.println("Creating pet with ID: " + testPetId);
        System.out.println("Pet Name: " + newPet.getName());
        System.out.println("Pet Status: " + newPet.getStatus());
        
        // Send POST request
        petClient.createPet(newPet)
            .then()
            .statusCode(200)
            .body("id", equalTo(testPetId.intValue()))
            .body("name", equalTo(newPet.getName()))
            .body("status", equalTo("available"))
            .body("category.name", equalTo("Dogs"))
            .body("tags", hasSize(2));
        
        System.out.println(" Pet created successfully!");
    }
    
    @Test(priority = 2)
    public void testVerifyCreatedPet() {
        System.out.println("\n=== TEST 2: VERIFY CREATED PET ===");
        
        System.out.println("Retrieving pet with ID: " + testPetId);
        
        // Verify pet was created by GET request
        petClient.getPetById(testPetId)
            .then()
            .statusCode(200)
            .body("id", equalTo(testPetId.intValue()))
            .body("status", equalTo("available"));
        
        System.out.println(" Pet verification successful!");
    }
    
    @Test(priority = 3)
    public void testUpdatePetStatus() {
        System.out.println("\n=== TEST 3: UPDATE PET STATUS ===");
        
        // Create updated pet object
        Pet updatedPet = TestDataGenerator.createPet(testPetId, "sold");
        updatedPet.setName("Updated " + updatedPet.getName());
        
        System.out.println("Updating pet ID: " + testPetId);
        System.out.println("New Status: sold");
        System.out.println("New Name: " + updatedPet.getName());
        
        // Send PUT request to update
        petClient.updatePet(updatedPet)
            .then()
            .statusCode(200)
            .body("id", equalTo(testPetId.intValue()))
            .body("status", equalTo("sold"))
            .body("name", containsString("Updated"));
        
        System.out.println(" Pet updated successfully!");
    }
    
    @Test(priority = 4)
    public void testVerifyUpdatedPet() {
        System.out.println("\n=== TEST 4: VERIFY UPDATED PET ===");
        
        System.out.println("Verifying updated pet with ID: " + testPetId);
        
        // Verify pet was updated
        petClient.getPetById(testPetId)
            .then()
            .statusCode(200)
            .body("id", equalTo(testPetId.intValue()))
            .body("status", equalTo("sold"))
            .body("name", containsString("Updated"));
        
        System.out.println(" Pet update verification successful!");
    }
    
    @Test(priority = 5)
    public void testUpdateNonExistingPet() {
        System.out.println("\n=== TEST 5: UPDATE NON-EXISTING PET ===");
        
        Long nonExistingId = 999999999L;
        Pet nonExistingPet = TestDataGenerator.createSimplePet(nonExistingId, "Ghost", "available");
        
        System.out.println("Attempting to update non-existing pet ID: " + nonExistingId);
        
        petClient.updatePet(nonExistingPet)
            .then()
            .statusCode(200); // Note: PetStore API returns 200 even for non-existing pets in PUT
        
        System.out.println(" Non-existing pet update test completed!");
    }
}
