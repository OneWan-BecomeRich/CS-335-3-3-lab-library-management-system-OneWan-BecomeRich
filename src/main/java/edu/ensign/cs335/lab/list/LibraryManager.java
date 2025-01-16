package edu.ensign.cs335.lab.list;

import java.util.List;

/**
 * CS 335 - Lists Lab
 * The LibraryManager interface defines the operations for managing a collection of items in a library.
 * @param <T> The type of items managed by the library.
 */

public interface LibraryManager<T> {

    /**
     * Adds an item T to the library.
     * @param item the item to be added
     */
    void addItem(T item);

    /**
     * Removes an item T from the library.
     * @param item the item T to be removed
     * @return true if the item T was removed, false otherwise
     */
    boolean itemExists(T item);

    /**
     * Retrieves an item from the library and returns it, thus removing it from the library.
     * @param index the index of the item to retrieve
     * @return the item at the specified index
     */
    T getItem(int index);

    /**
     * Returns the total number of items in the library.
     * @return the number of items in the library
     */
    int getItemsCount();

    /**
     * Returns a list of all the items in the library.
     * @return a List of all items
     */
    List<T> getAllItems();
}
