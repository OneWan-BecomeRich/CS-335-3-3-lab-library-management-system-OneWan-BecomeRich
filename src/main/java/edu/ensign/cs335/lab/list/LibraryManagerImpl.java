package edu.ensign.cs335.lab.list;

import java.util.LinkedList;
import java.util.List;

/**
 * Name:
 * Class: CS 335 - Lists lab
 * Implementation of the methods declared in the LibraryManager inteface.
 */
public class LibraryManagerImpl<T> implements LibraryManager<T> {

    private List<T> items;

    public LibraryManagerImpl() {
        // TODO Initialize the items instance variable.
    }

    @Override
    public void addItem(T item) {
        // TODO Implement this method.
    }

    @Override
    public boolean itemExists(T item) {

        // TODO Implement this method.

        return false;
    }

    @Override
    public T getItem(int index) {
        // TODO Implement this method.
        return null;
    }

    /**
     * Returns an integer representing the count of items in the Library.
     * @return An integer representing the count of items in the library.
     */
    @Override
    public int getItemsCount() {
        // TODO Implement this method.
        return -1;
    }

    /**
     * Returns a List of type T elements that are found in the library.
     * @return List<T> that contains all elements in the library.
     */
    @Override
    public List<T> getAllItems() {
        // TODO Implement this method.
        return null;
    }
}