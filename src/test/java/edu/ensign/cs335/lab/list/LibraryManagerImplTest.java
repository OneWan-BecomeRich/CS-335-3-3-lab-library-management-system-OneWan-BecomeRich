package edu.ensign.cs335.lab.list;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LibraryManagerImplTest extends Assertions {

    private LibraryManager<String> libraryManager;

    @BeforeEach
    void setUp() {
        libraryManager = new LibraryManagerImpl<>();
    }

    @Test
    void testAddItem() {
        libraryManager.addItem("The Catcher in the Rye");
        assertEquals(1, libraryManager.getItemsCount());
        assertEquals("The Catcher in the Rye", libraryManager.getItem(0));
    }

    @Test
    void testItemExists() {
        libraryManager.addItem("1984");
        assertTrue(libraryManager.itemExists("1984"));
        assertFalse(libraryManager.itemExists("The Great Gatsby"));
        assertEquals(1, libraryManager.getItemsCount());
    }

    @Test
    void testItemExistsWithEmptyList() {
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> libraryManager.itemExists("1984"));
        assertEquals("There are no items to remove.", e.getMessage());
    }

    @Test
    void testGetItem() {
        libraryManager.addItem("Moby Dick");
        libraryManager.addItem("War and Peace");
        assertEquals("Moby Dick", libraryManager.getItem(0));
        assertEquals("War and Peace", libraryManager.getItem(1));
        IllegalStateException e1 = assertThrows(IllegalStateException.class, () -> libraryManager.getItem(2)); // Out of bounds
        assertEquals("You are looking for an item outside the capacity of the library.", e1.getMessage());
        IllegalStateException e2 = assertThrows(IllegalStateException.class, () -> libraryManager.getItem(-1)); // Out of bounds
        assertEquals("You are looking for an item outside the capacity of the library.", e2.getMessage());
    }

    @Test
    void testGetItemWithEmptyList() {
        LibraryManager<String> libraryManager = new LibraryManagerImpl<>();
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> libraryManager.getItem(4));
        assertEquals("There are no items to return.", e.getMessage());
    }

    @Test
    void testGetItemCount() {
        assertEquals(0, libraryManager.getItemsCount());
        libraryManager.addItem("Pride and Prejudice");
        assertEquals(1, libraryManager.getItemsCount());
    }

    @Test
    void testGetAllItems() {
        libraryManager.addItem("To Kill a Mockingbird");
        libraryManager.addItem("The Lord of the Rings");
        assertEquals(2, libraryManager.getAllItems().size());
        assertEquals("To Kill a Mockingbird", libraryManager.getAllItems().get(0));
        assertEquals("The Lord of the Rings", libraryManager.getAllItems().get(1));
    }
}