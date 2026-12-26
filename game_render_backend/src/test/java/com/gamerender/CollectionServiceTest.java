package com.gamerender;

import com.gamerender.exceptions.CollectionAlreadyExistsException;
import com.gamerender.exceptions.CollectionNotFoundException;
import com.gamerender.models.Category;
import com.gamerender.models.Collection;
import com.gamerender.repositories.CollectionRepository;
import com.gamerender.service.CategoryService;
import com.gamerender.service.CollectionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CollectionServiceTest {
    @Mock CollectionRepository repository;
    @Mock CategoryService categories;
    @InjectMocks CollectionService service;

    @Test
    void duplicateNameStopsBeforeWriting() {
        when(repository.existsByCollectionName("Caves")).thenReturn(true);
        assertThrows(CollectionAlreadyExistsException.class, () -> service.createCollection("Caves", 3L));
        verify(repository, never()).save(any());
        verifyNoInteractions(categories);
    }

    @Test
    void creationUsesTheStoredCategory() {
        Category category = new Category();
        when(categories.getCategoryById(3L)).thenReturn(category);
        when(repository.save(any(Collection.class))).thenAnswer(call -> call.getArgument(0));
        Collection created = service.createCollection("Caves", 3L);
        assertSame(category, created.getCategory());
        assertEquals("Caves", created.getCollectionName());
    }

    @Test
    void missingCollectionHasADomainError() {
        assertThrows(CollectionNotFoundException.class, () -> service.getCollectionById(404L));
    }
}
