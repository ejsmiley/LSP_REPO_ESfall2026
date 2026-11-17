package org.howard.edu.lsp.assignment6;

import java.util.TreeSet;

/**
 * Represents a mathematical set of integers
 * Sets can't contain duplicates
 * Elements kept in ascending order
 * 
 * @author Evan Smiley 004002998
 */

public class IntegerSet {
    
    private final TreeSet<Integer> elements = new TreeSet<>();

    /** Constructs a new empty IntegerSet */
    public IntegerSet() { }

    /** Removes all elements from this set */
    public void clear() {
        elements.clear();
    }
    /**
     * Returns the number of elements in this set
     */
    public int length() {
        return elements.size();
    }

    /**
     * Determines whether this set contains the same elements as another set
     */
    public boolean equals(IntegerSet b) {
    return b != null && elements.equals(b.elements);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof IntegerSet)) {
            return false;
        }

        IntegerSet b = (IntegerSet) obj;
        return elements.equals(b.elements);
    }
    /**
     * Ensures that equal sets have the same hash code
     */
    @Override
    public int hashCode() {
        return elements.hashCode();
    }

    /**
     * Determines whether this set contains the given value.
     */
    public boolean contains(int value) {
        return elements.contains(value);
    }

    /**
     * Returns the largest element in this set
     */
    public int largest() {
        if (elements.isEmpty()) {
            throw new IllegalStateException("Set is empty");
        }
        return elements.last();
    }

    /**
     * Returns the smallest element in this set
     */
    public int smallest() {
        if (elements.isEmpty()) {
            throw new IllegalStateException("Set is empty");
        }
        return elements.first();
    }

    /**
     * Adds an item to this set(Duplicates ignored)
     */
    public void add(int item) {
        elements.add(item);
    }

    /**
     * Removes an item from this set
     */
    public void remove(int item) {
        elements.remove(item);
    }

    /**
     * Returns a new set containing all elements in either set
     */
    public IntegerSet union(IntegerSet b) {
        IntegerSet r = new IntegerSet();
        r.elements.addAll(this.elements);
        if (b != null) r.elements.addAll(b.elements);
        return r;
    }

    /**
     * Returns a new set containing elements present in both sets.
     */
    public IntegerSet intersect(IntegerSet b) {
        IntegerSet r = new IntegerSet();
        if (b == null) return r;
        for (Integer v : elements) {
            if (b.elements.contains(v)) r.elements.add(v);
        }
        return r;
    }

    /**
     * Returns a new set containing elemtns in this set but not in b.
     */
    public IntegerSet diff(IntegerSet b) {
        IntegerSet r = new IntegerSet();
        r.elements.addAll(this.elements);
        if (b != null) r.elements.removeAll(b.elements);
        return r;
    }

    /**
     * Returns a new set with elements in b but not in this set
     */
    public IntegerSet complement(IntegerSet b) {
        IntegerSet r = new IntegerSet();
        if (b != null) {
            r.elements.addAll(b.elements);
            r.elements.removeAll(this.elements);
        }
        return r;
    }

    /**
     * Determines whether every element of this set is in b
     */
    public boolean isSubsetOf(IntegerSet b) {
        if (b == null) return elements.isEmpty();
        return b.elements.containsAll(this.elements);
    }

    /** 
     * Determines whether the two sets share no elements
     */
    public boolean isDisjoint(IntegerSet b) {
        if (b == null) return true;
        for (Integer v : elements) {
            if (b.elements.contains(v)) return false;
        }
        return true;
    }

    /**
     * Returns a new set containing elements that occurs in exactly one of the two sets
     */
    public IntegerSet symmetricDiff(IntegerSet b) {
        IntegerSet r = union(b);
        r.elements.removeAll(intersect(b).elements);
        return r;
    }

    /**
     * Determines whether this set contains no elements
     */
    public boolean isEmpty() {
        return elements.isEmpty();
    }

    /**
     * Returns a string representation in ascending order
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        boolean first = true;
        for (Integer v : elements) {
            if (!first) sb.append(", ");
            sb.append(v);
            first = false;
        }
        return sb.append("]").toString();
    }
}
