package kh.edu.istad.stockms.repository;

import kh.edu.istad.stockms.model.Category;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
public class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void testFilterCategories() {

        String name = "nic";

        Sort sort = Sort.by(Sort.Direction.ASC, "id", "name");

        List<Category> categories =
                categoryRepository.filterCategories(name, sort);

        categories.forEach(category -> {
            System.out.println(
                    "Category Found: " + category.getId()
                            + " - " + category.getName()
            );
        });
    }
}