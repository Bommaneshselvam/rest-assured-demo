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
        testPetId = System.currentTimeMillis();
        System.out.println("=== PET STORE API TESTS STARTING ===");
        System.out.println("Test Pet ID: " + testPetId);
    }
    
    @Test(priority = 1)
    public void testCreateNewPet() {
        System.out.println("\n📝 TEST 1: CREATE NEW PET (POST)");
        
        Pet newPet = TestDataGenerator.createPet(testPetId, "available", "Buddy");
        
        System.out.println("Creating pet:");
        System.out.println("  ID: " + newPet.getId());
        System.out.println("  Name: " + newPet.getName());
        System.out.println("  Status: " + newPet.getStatus());
        
        petClient.createPet(newPet)
            .then()
            .statusCode(200)
            .body("id", equalTo(testPetId.intValue()))
            .body("name", equalTo("Buddy"))
            .body("status", equalTo("available"));
        
        System.out.println("✅ POST Request - Pet created successfully!");
    }
    
    @Test(priority = 2)
    public void testVerifyCreatedPet() {
        System.out.println("\n🔍 TEST 2: VERIFY CREATED PET (GET)");
        
        System.out.println("Verifying pet with ID: " + testPetId);
        
        petClient.getPetById(testPetId)
            .then()
            .statusCode(200)
            .body("id", equalTo(testPetId.intValue()))
            .body("name", equalTo("Buddy"))
            .body("status", equalTo("available"));
        
        System.out.println("✅ GET Request - Pet verification successful!");
    }
    
    @Test(priority = 3)
    public void testUpdatePetStatus() {
        System.out.println("\n🔄 TEST 3: UPDATE PET STATUS (PUT)");
        
        Pet updatedPet = TestDataGenerator.createPet(testPetId, "sold", "Buddy The Champion");
        
        System.out.println("Updating pet:");
        System.out.println("  ID: " + updatedPet.getId());
        System.out.println("  New Name: " + updatedPet.getName());
        System.out.println("  New Status: " + updatedPet.getStatus());
        
        petClient.updatePet(updatedPet)
            .then()
            .statusCode(200)
            .body("id", equalTo(testPetId.intValue()))
            .body("status", equalTo("sold"))
            .body("name", equalTo("Buddy The Champion"));
        
        System.out.println("✅ PUT Request - Pet updated successfully!");
    }
    
    @Test(priority = 4)
    public void testVerifyUpdatedPet() {
        System.out.println("\n🔍 TEST 4: VERIFY UPDATED PET (GET)");
        
        System.out.println("Verifying updated pet with ID: " + testPetId);
        
        petClient.getPetById(testPetId)
            .then()
            .statusCode(200)
            .body("id", equalTo(testPetId.intValue()))
            .body("status", equalTo("sold"))
            .body("name", equalTo("Buddy The Champion"));
        
        System.out.println("✅ GET Request - Update verification successful!");
    }
}
