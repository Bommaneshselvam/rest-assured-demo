package utils;

import com.github.javafaker.Faker;
import models.Category;
import models.Pet;
import models.Tag;
import java.util.Arrays;
import java.util.Collections;

public class TestDataGenerator {
    
    private static final Faker faker = new Faker();
    
    public static Pet createPet(Long id, String status) {
        Pet pet = new Pet();
        pet.setId(id);
        pet.setName(faker.funnyName().name());
        pet.setStatus(status);
        
        // Set category
        Category category = new Category();
        category.setId(1L);
        category.setName("Dogs");
        pet.setCategory(category);
        
        // Set photo URLs
        pet.setPhotoUrls(Arrays.asList(
            "https://example.com/photo1.jpg",
            "https://example.com/photo2.jpg"
        ));
        
        // Set tags
        Tag tag1 = new Tag(1L, "friendly");
        Tag tag2 = new Tag(2L, "trained");
        pet.setTags(Arrays.asList(tag1, tag2));
        
        return pet;
    }
    
    public static Pet createSimplePet(Long id, String name, String status) {
        return new Pet(id, name, status);
    }
}
