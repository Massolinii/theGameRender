package com.gamerender.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gamerender.exceptions.CollectionAlreadyExistsException;
import com.gamerender.exceptions.CollectionNotFoundException;
import com.gamerender.models.Category;
import com.gamerender.models.Collection;
import com.gamerender.repositories.CollectionRepository;

@Service
public class CollectionService {
    
    private final CollectionRepository collectionRepository;
    private final CategoryService categoryService;

    public CollectionService(CollectionRepository collectionRepository, CategoryService categoryService) {
        this.collectionRepository = collectionRepository;
        this.categoryService = categoryService;
    }

    public List<Collection> getAllCollections() {
        return collectionRepository.findAll();
    }
    
    public Collection getCollectionById(Long id) {
        return collectionRepository.findById(id)
                .orElseThrow(() -> new CollectionNotFoundException("Collection not found with ID: " + id));
    }

    public List<Collection> getCollectionsByCategory(Category category) {
        return collectionRepository.findCollectionsByCategory(category);
    }
    
    public boolean existsById(Long id) {
        return collectionRepository.existsById(id);
    }
    

    public Collection createCollection(String collectionName, Long categoryId) {
        if (collectionRepository.existsByCollectionName(collectionName)) {
            throw new CollectionAlreadyExistsException("Collection already exists: " + collectionName);
        }
        Category category = categoryService.getCategoryById(categoryId);
        return collectionRepository.save(new Collection(collectionName, category));
    }

    public Collection updateCollection(Collection collection) {
        Collection existing = getCollectionById(collection.getCollectionID());
        existing.setCollectionName(collection.getCollectionName());
        return collectionRepository.save(existing);
    }

    public String deleteCollection(Long id) {
        if (collectionRepository.existsById(id)) {
            collectionRepository.deleteById(id);
            return "Collection eliminated.";
        } else {
            throw new CollectionNotFoundException("Collection not found with ID: " + id);
        }       
    }
}
