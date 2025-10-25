package utils;

import models.Category;
import models.Pet;
import models.Tag;
import java.util.Arrays;

public class TestDataGenerator {
    
    public static Pet createPet(Long id, String status, String name) {
        Pet pet = new Pet();
        pet.setId(id);
        pet.setName(name);
        pet.setStatus(status);
        
        Category category = new Category();
        category.setId(1L);
        category.setName("Dogs");
        pet.setCategory(category);
        
        pet.setPhotoUrls(Arrays.asList(
            "https://example.com/photo1.jpg"
        ));
        
        Tag tag1 = new Tag(1L, "friendly");
        Tag tag2 = new Tag(2L, "trained");
        pet.setTags(Arrays.asList(tag1, tag2));
        
        return pet;
    }
}
