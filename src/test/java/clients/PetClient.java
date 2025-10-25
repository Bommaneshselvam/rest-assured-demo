package clients;

import io.restassured.response.Response;
import models.Pet;
import static io.restassured.RestAssured.given;

public class PetClient {
    
    private static final String PET_PATH = "/pet";
    
    // POST - Create new pet
    public Response createPet(Pet pet) {
        return given()
                .body(pet)
            .when()
                .post(PET_PATH);
    }
    
    // PUT - Update existing pet
    public Response updatePet(Pet pet) {
        return given()
                .body(pet)
            .when()
                .put(PET_PATH);
    }
    
    // GET - Get pet by ID
    public Response getPetById(Long petId) {
        return given()
                .pathParam("petId", petId)
            .when()
                .get(PET_PATH + "/{petId}");
    }
    
    // GET - Get pet by status
    public Response getPetsByStatus(String status) {
        return given()
                .queryParam("status", status)
            .when()
                .get(PET_PATH + "/findByStatus");
    }
    
    // GET - Get all available pets (demo purpose)
    public Response getAvailablePets() {
        return getPetsByStatus("available");
    }
}

