// package com.examly.springapp.controller;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.PageRequest;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import com.examly.springapp.model.Category;
// import com.examly.springapp.service.CategoryService;

// @RestController
// @RequestMapping("/api/categories")
// public class CategoryController {

//     @Autowired
//     private CategoryService categoryService;

//     // POST /api/categories
//     @PostMapping
//     public ResponseEntity<Category> addCategory(@RequestBody Category category) {
//         if (category.getCategoryName() == null || category.getCategoryName().trim().isEmpty()) {
//             // Empty category name -> Bad Request
//             return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
//         }

//         Category saved = categoryService.add(category);
//         return new ResponseEntity<>(saved, HttpStatus.CREATED);
//     }

//     // GET /api/categories
//     @GetMapping
//     public ResponseEntity<List<Category>> getAllCategories() {
//         List<Category> categories = categoryService.getAll();
//         if (categories.isEmpty()) {
//             // No categories -> No Content
//             return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
//         }
//         return ResponseEntity.ok(categories);
//     }

//     // GET /api/categories/{id}
//     @GetMapping("/{id}")
//     public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
//         Category category = categoryService.getById(id);
//         if (category == null) {
//             return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//         }
//         return ResponseEntity.ok(category);
//     }



//     // PUT /api/categories/{id}
//     @PutMapping("/{id}")
//     public ResponseEntity<Category> updateCategory(@PathVariable Long id, @RequestBody Category category) {
//         if (category.getCategoryName() == null || category.getCategoryName().trim().isEmpty()) {
//             return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
//         }

//         Category updated = categoryService.update(id, category);
//         if (updated == null) {
//             return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//         }
//         return ResponseEntity.ok(updated);
//     }

//     // GET /api/categories/page/{page}/{size} -> Pagination
//     @GetMapping("/page/{page}/{size}")
//     public ResponseEntity<Page<Category>> getCategoriesWithPagination(
//             @PathVariable int page,
//             @PathVariable int size) {

//         Page<Category> result = categoryService.paginate(PageRequest.of(page, size));
//         return ResponseEntity.ok(result);
//     }
//     // DELETE /api/categories/{id}
// @DeleteMapping("/{id}")
// public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
//     Category category = categoryService.getById(id);
//     if (category == null) {
//         return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // 404 if not found
//     }

//     categoryService.delete(id);
//     return ResponseEntity.noContent().build(); // 204 No Content if deleted
// }

// }

package com.examly.springapp.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Category;
import com.examly.springapp.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public ResponseEntity<?> addCategory(@RequestBody Category category) {
        if (category.getCategoryName() == null || category.getCategoryName().trim().isEmpty()) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Category name cannot be empty");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
        Category saved = categoryService.addCategory(category);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAllCategories() {
        List<Category> categories = categoryService.getAllCategories();
        if (categories.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
        try {
            Category category = categoryService.getCategoryById(id);
            return ResponseEntity.ok(category);
        } catch (ResourceNotFoundException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Long id, @RequestBody Category category) {
        if (category.getCategoryName() == null || category.getCategoryName().trim().isEmpty()) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Category name cannot be empty");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            Category updated = categoryService.updateCategory(id, category);
            return ResponseEntity.ok(updated);
        } catch (ResourceNotFoundException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Category>> getCategoriesWithPagination(
            @PathVariable int page,
            @PathVariable int size) {
        Page<Category> result = categoryService.paginate(PageRequest.of(page, size));
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
        try {
            categoryService.deleteCategory(id);
            return ResponseEntity.noContent().build();
        } catch (ResourceNotFoundException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }
}
