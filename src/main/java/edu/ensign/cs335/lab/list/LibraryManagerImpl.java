package edu.ensign.cs335.lab.list;

import java.util.LinkedList;
import java.util.List;

/**
 * Name: Wan
 * Class: CS 335 - Lists lab
 * Implementation of the methods declared in the LibraryManager inteface.
 * @param <T> The type of items managed by the library.
 */
public final class LibraryManagerImpl<T> implements LibraryManager<T> {

    /**
     * The list of items in the library.
     */
    private final List<T> items;

    /**
     * Constructs a new LibraryManagerImpl with an empty list of items.
     *
     */
    public LibraryManagerImpl() {
        // TODO Initialize the items instance variable.
        this.items = new LinkedList<>();

    }

    /**
     * Adds an item T to the library.
     *
     * @param item the item to be added (must not be null)
     */
    @Override
    public void addItem(final T item) {
        // TODO Implement this method.
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }
        this.items.add(item);
    }

    /**
     * Checks if the specified item exists in the library.
     *
     * @param item the item to be checked
     * @return true if the item is present, otherwise false
     * @throws IllegalStateException if the library is empty
     */
    @Override
    public boolean itemExists(final T item) {

        // TODO Implement this method.
        if (this.items.isEmpty()) {
            throw new IllegalStateException("There are no items to remove.");
        }
        return this.items.contains(item);
    }

    /**
     * Retrieves an item at the specified index from the library without removing it.
     *
     * @param index the index of the item
     * @return the item at the given index
     * @throws IllegalStateException if the library is empty or index is out of bounds
     */
    @Override
    public T getItem(final int index) {
        // TODO Implement this method.
        if (this.items.isEmpty()) {
            throw new IllegalStateException("There are no items to return.");
        }
        if (index < 0 || index >= this.items.size()) {
            throw new IllegalStateException("You are looking for an item outside the capacity of the library.");
        }
        return this.items.get(index);
    }

    /**
     * Returns the total count of items in the library.
     *
     * @return the number of items
     */
    @Override
    public int getItemsCount() {
        // TODO Implement this method.
        return this.items.size();
    }

    /**
     * Returns a list of all items currently in the library.
     *
     * @return a new List containing all items in the library
     */
    @Override
    public List<T> getAllItems() {
        // TODO Implement this method.
        return new LinkedList<>(this.items);
    }
}
