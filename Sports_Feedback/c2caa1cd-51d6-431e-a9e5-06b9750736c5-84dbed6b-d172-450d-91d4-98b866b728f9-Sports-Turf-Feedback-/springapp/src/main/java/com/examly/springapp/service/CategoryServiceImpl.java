// // // package com.examly.springapp.service;

// // import java.util.List;

// // import org.springframework.beans.factory.annotation.Autowired;
// // import org.springframework.data.domain.Page;
// // import org.springframework.data.domain.Pageable;
// // import org.springframework.stereotype.Service;

// // import com.examly.springapp.exception.ResourceNotFoundException;
// // import com.examly.springapp.model.Category;
// // import com.examly.springapp.repository.CategoryRepo;

// // @Service
// // public class CategoryServiceImpl implements CategoryService {

// //     @Autowired
// //     private CategoryRepo categoryRepo;

// //     @Override
// //     public Category addCategory(Category category) {
// //         return categoryRepo.save(category);
// //     }

// //     @Override
// //     public List<Category> getAllCategories() {
// //         return categoryRepo.findAll();
// //     }

// //     @Override
// //     public Category getCategoryById(Long id) {
// //         return categoryRepo.findById(id)
// //                 .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
// //     }

// //     @Override
// //     public Category updateCategory(Long id, Category category) {
// //         Category existing = categoryRepo.findById(id)
// //                 .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));

// //         existing.setCategoryName(category.getCategoryName());
// //         return categoryRepo.save(existing);
// //     }

// //     @Override
// //     public Page<Category> paginate(Pageable pageable) {
// //         return categoryRepo.findAll(pageable);
// //     }

// //     @Override
// //     public void deleteCategory(Long id) {
// //         Category existing = categoryRepo.findById(id)
// //                 .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
// //         categoryRepo.delete(existing);
// //     }
// // }
// package com.examly.springapp.service;

// import java.util.List;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.Pageable;
// import org.springframework.stereotype.Service;

// import com.examly.springapp.exception.ResourceNotFoundException;
// import com.examly.springapp.model.Category;
// import com.examly.springapp.repository.CategoryRepo;

// @Service
// public class CategoryServiceImpl implements CategoryService {

//     @Autowired
//     private CategoryRepo categoryRepo;

//     @Override
//     public Category addCategory(Category category) {
//         return categoryRepo.save(category);
//     }

//     @Override
//     public List<Category> getAllCategories() {
//         return categoryRepo.findAll();
//     }

//     // ⭐ EXACT format you asked
//     @Override
//     public Category getCategoryById(Long id) {
//         return categoryRepo.findById(id)
//                 .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
//     }

//     // ⭐ EXACT format you asked
//     @Override
//     public Category updateCategory(Long id, Category category) {
//         Category existing = categoryRepo.findById(id)
//                 .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));

//         existing.setCategoryName(category.getCategoryName());
//         return categoryRepo.save(existing);
//     }

//     @Override
//     public Page<Category> paginate(Pageable pageable) {
//         return categoryRepo.findAll(pageable);
//     }

//     @Override
//     public void deleteCategory(Long id) {
//         Category existing = categoryRepo.findById(id)
//                 .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));

//         categoryRepo.delete(existing);
//     }
// }


package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;

    @Override
    public Category addCategory(Category category) {
        try {
            return categoryRepo.save(category);
        } catch (Exception e) {
            throw new RuntimeException("Failed to add category: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Category> getAllCategories() {
        try {
            return categoryRepo.findAll();
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch categories: " + e.getMessage(), e);
        }
    }

    @Override
    public Category getCategoryById(Long id) {
        try {
            return categoryRepo.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        } catch (ResourceNotFoundException e) {
            throw e; // propagate not found exception
        } catch (Exception e) {
            throw new RuntimeException("Error fetching category by id: " + id, e);
        }
    }

    @Override
    public Category updateCategory(Long id, Category category) {
        try {
            Category existing = categoryRepo.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));

            existing.setCategoryName(category.getCategoryName());
            return categoryRepo.save(existing);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Failed to update category with id: " + id, e);
        }
    }

    @Override
    public Page<Category> paginate(Pageable pageable) {
        try {
            return categoryRepo.findAll(pageable);
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch paginated categories: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteCategory(Long id) {
        try {
            Category existing = categoryRepo.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
            categoryRepo.delete(existing);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Failed to delete category with id: " + id, e);
        }
    }
}
