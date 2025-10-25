package clients;

import io.restassured.response.Response;
import models.Pet;
import static io.restassured.RestAssured.given;

public class PetClient {
    
    private static final String PET_PATH = "/pet";
    
    public Response createPet(Pet pet) {
        return given()
                .body(pet)
            .when()
                .post(PET_PATH);
    }
    
    public Response updatePet(Pet pet) {
        return given()
                .body(pet)
            .when()
                .put(PET_PATH);
    }
    
    public Response getPetById(Long petId) {
        return given()
                .pathParam("petId", petId)
            .when()
                .get(PET_PATH + "/{petId}");
    }
    
    public Response deletePet(Long petId) {
        return given()
                .pathParam("petId", petId)
            .when()
                .delete(PET_PATH + "/{petId}");
    }
}
