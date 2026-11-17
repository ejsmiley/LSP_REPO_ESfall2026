package org.howard.edu.lsp.assignment6;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Assignment 6: JUnit 5 tests for IntegerSet.
 *
 * @author Evan Smiley - 004002998
 */
public class IntegerSetTest {

    /** Helper: build an IntegerSet from varargs. */
    private static IntegerSet set(int... values) {
        IntegerSet s = new IntegerSet();
        for (int v : values) s.add(v);
        return s;
    }

    //clear()

    /**
     * Create a populated set; call clear(); assert that it is empty and its length is zero.
     */
    @Test
    public void testClearClearsPopulatedSet() {
        IntegerSet s = set(1, 2, 3);
        s.clear();
        assertTrue(s.isEmpty());
        assertEquals(0, s.length());
        assertEquals("[]", s.toString());
    }

    /**
     * Clear an already empty set; verify it remains empty.
     */
    @Test
    public void testClearClearsEmptySet() {
        IntegerSet s = set();
        s.clear();
        assertTrue(s.isEmpty());
        assertEquals(0, s.length());
        assertEquals("[]", s.toString());
    }

    // length()

    /**
     * Add repeated and unique integers; assert the number of distinct elements.
     */
    @Test
    public void testLengthCountsUniqueElements() {
        IntegerSet s = set(3, 3, 2, 1, 1);
        assertEquals(3, s.length());
    }

    /**
     * Verify a new empty set has length zero.
     */
    @Test
    public void testLengthEmptySetLength() {
        assertEquals(0, new IntegerSet().length());
    }

    // equals()

    /**
     * Construct sets with identical elements in different insertion orders; assert equality.
     */
    @Test
    public void testEqualsIgnoresInsertionOrder() {
        IntegerSet a = set(1, 2, 3);
        IntegerSet b = set(3, 1, 2);
        assertTrue(a.equals(b));
        assertTrue(b.equals(a));
    }

    /**
     * Construct sets of equal length with different elements; assert inequality.
     */
    @Test
    public void testEqualsDetectsDifferentContents() {
        IntegerSet a = set(1, 2);
        IntegerSet b = set(1, 3);
        assertFalse(a.equals(b));
        assertFalse(b.equals(a));
    }

    /**
     * Verify two separately constructed empty sets compare equal.
     */
    @Test
    public void testEqualsEmptySetsEqual() {
        assertTrue(new IntegerSet().equals(new IntegerSet()));
    }

    /**
     * Verify a set equals itself and differs from a set of another size.
     */
    @Test
    public void testEqualsSameObjectAndDifferentSizes() {
        IntegerSet s = set(-1, 0);
        assertTrue(s.equals(s));
        assertFalse(s.equals(set(-1)));
        assertFalse(s.equals(set(-1, 0, 1)));
    }

    //contains()

    /**
     * Verify contains() is true for a present element and false for an absent one.
     */
    @Test
    public void testContainsPresentAndAbsent() {
        IntegerSet s = set(-3, 0, 9);
        assertTrue(s.contains(-3));
        assertTrue(s.contains(0));
        assertTrue(s.contains(9));
        assertFalse(s.contains(8));
        assertFalse(s.contains(-4));
    }

    /**
     * Verify an empty set does not contain an arbitrary integer.
     */
    @Test
    public void testContainsEmptySetContainsNothing() {
        IntegerSet s = new IntegerSet();
        assertFalse(s.contains(0));
        assertFalse(s.contains(1));
        assertFalse(s.contains(-1));
    }

    //largest()

    /**
     * Verify largest() returns the maximum across negative, zero, and positive values.
     */
    @Test
    public void testLargestNegativeAndPositiveValues() {
        IntegerSet s = set(-20, -5, 0, 13);
        assertEquals(13, s.largest());
    }

    /**
     * Use assertThrows() to verify IllegalStateException for an empty set.
     */
    @Test
    public void testLargestEmptySetThrowsException() {
        IntegerSet s = new IntegerSet();
        assertThrows(IllegalStateException.class, () -> s.largest());
    }

    //smallest()

    /**
     * Verify smallest() returns the minimum across negative, zero, and positive values.
     */
    @Test
    public void testSmallestNegativeAndPositiveValues() {
        IntegerSet s = set(20, -5, 0, 13);
        assertEquals(-5, s.smallest());
    }

    /**
     * Use assertThrows() to verify IllegalStateException for an empty set.
     */
    @Test
    public void testSmallestEmptySetThrowsException() {
        IntegerSet s = new IntegerSet();
        assertThrows(IllegalStateException.class, () -> s.smallest());
    }

    // add()

    /**
     * Add the same integer repeatedly; verify only one copy exists.
     */
    @Test
    public void testAddIgnoresDuplicates() {
        IntegerSet s = set(4, 4, 4);
        assertEquals(1, s.length());
        assertEquals("[4]", s.toString());
    }

    /**
     * Add Integer.MIN_VALUE, Integer.MAX_VALUE, and zero; verify all are represented.
     */
    @Test
    public void testAddHandlesIntegerBoundaries() {
        IntegerSet s = set(Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
        assertEquals(3, s.length());
        assertTrue(s.contains(Integer.MIN_VALUE));
        assertTrue(s.contains(Integer.MAX_VALUE));
        assertTrue(s.contains(0));
        assertEquals("[-2147483648, 0, 2147483647]", s.toString());
    }

    //remove()

    /**
     * Remove a present element; verify it is absent and others remain.
     */
    @Test
    public void testRemoveRemovesExistingElement() {
        IntegerSet s = set(1, 2, 3);
        s.remove(2);
        assertFalse(s.contains(2));
        assertTrue(s.contains(1));
        assertTrue(s.contains(3));
        assertEquals("[1, 3]", s.toString());
    }

    /**
     * Remove an absent element; verify the set is unchanged.
     */
    @Test
    public void testRemoveIgnoresAbsentElement() {
        IntegerSet s = set(1);
        s.remove(9);
        assertEquals(1, s.length());
        assertTrue(s.contains(1));
        assertEquals("[1]", s.toString());
    }

    //union()

    /**
     * Verify union() contains all distinct elements from two overlapping sets.
     */
    @Test
    public void testUnionOverlappingSets() {
        IntegerSet a = set(-3, 0, 8);
        IntegerSet b = set(8, 11);
        IntegerSet r = a.union(b);
        assertEquals("[-3, 0, 8, 11]", r.toString());
        assertEquals(4, r.length());
    }

    /**
     * Verify union with an empty set and with the same object.
     */
    @Test
    public void testUnionEmptyAndSameOperand() {
        IntegerSet s = set(1, 2);
        assertEquals("[1, 2]", s.union(new IntegerSet()).toString());
        assertEquals("[1, 2]", s.union(s).toString());
    }

    /**
     * Verify both inputs remain unchanged; modify the result and verify the inputs are still unchanged.
     */
    @Test
    public void testUnionDoesNotMutateInputs() {
        IntegerSet a = set(1, 2);
        IntegerSet b = set(2, 3);
        IntegerSet r = a.union(b);
        assertNotSame(a, r);
        assertNotSame(b, r);
        assertEquals("[1, 2]", a.toString());
        assertEquals("[2, 3]", b.toString());
        r.add(99);
        assertEquals("[1, 2]", a.toString());
        assertEquals("[2, 3]", b.toString());
    }

    //intersect()

    /**
     * Verify intersection contains exactly the shared elements.
     */
    @Test
    public void testIntersectOverlappingSets() {
        IntegerSet a = set(-3, 0, 8);
        IntegerSet b = set(8, -3, 11);
        IntegerSet r = a.intersect(b);
        assertEquals("[-3, 8]", r.toString());
        assertEquals(2, r.length());
    }

    /**
     * Verify disjoint intersection is empty and self-intersection is unchanged.
     */
    @Test
    public void testIntersectDisjointAndSameOperand() {
        assertEquals("[]", set(1).intersect(set(2)).toString());
        IntegerSet s = set(1, 2);
        assertEquals("[1, 2]", s.intersect(s).toString());
    }

    /**
     * Modify the intersection result and verify both input sets remain unchanged.
     */
    @Test
    public void testIntersectIndependentResult() {
        IntegerSet a = set(1, 2);
        IntegerSet b = set(2, 3);
        IntegerSet r = a.intersect(b);
        assertNotSame(a, r);
        assertNotSame(b, r);
        r.remove(2);
        assertEquals("[1, 2]", a.toString());
        assertEquals("[2, 3]", b.toString());
    }

    //diff()

    /**
     * Verify A.diff(B) returns elements in A but not B, and distinguish direction.
     */
    @Test
    public void testDiffDirectionMatters() {
        assertEquals("[1]", set(1, 2, 3).diff(set(2, 3, 4)).toString());
        assertEquals("[4]", set(2, 3, 4).diff(set(1, 2, 3)).toString());
    }

    /**
     * Verify difference with an empty set and difference with itself.
     */
    @Test
    public void testDiffEmptyAndSameOperand() {
        IntegerSet s = set(1, 2);
        assertEquals("[]", s.diff(s).toString());
        assertEquals("[1, 2]", s.diff(new IntegerSet()).toString());
        assertEquals("[]", new IntegerSet().diff(s).toString());
    }

    /**
     * Modify the difference result and verify neither input changes.
     */
    @Test
    public void testDiffIndependentResult() {
        IntegerSet a = set(1, 2);
        IntegerSet b = set(2, 3);
        IntegerSet r = a.diff(b);
        r.add(99);
        assertEquals("[1, 2]", a.toString());
        assertEquals("[2, 3]", b.toString());
    }

    //complement()

    /**
     * Verify A.complement(B) returns elements in B but not A.
     */
    @Test
    public void testComplementReverseDifference() {
        assertEquals("[4]", set(1, 2, 3).complement(set(2, 3, 4)).toString());
        assertEquals("[1]", set(2, 3, 4).complement(set(1, 2, 3)).toString());
    }

    /**
     * Verify complement with an empty receiver and with an empty argument.
     */
    @Test
    public void testComplementEmptyOperands() {
        assertEquals("[5]", new IntegerSet().complement(set(5)).toString());
        assertEquals("[]", set(5).complement(new IntegerSet()).toString());
    }

    /**
     * Modify the complement result and verify neither input changes.
     */
    @Test
    public void testComplementIndependentResult() {
        IntegerSet a = set(1, 2);
        IntegerSet b = set(2, 3);
        IntegerSet r = a.complement(b);
        r.add(99);
        assertEquals("[1, 2]", a.toString());
        assertEquals("[2, 3]", b.toString());
    }

    //isSubsetOf()

    /**
     * Verify a proper subset is recognized.
     */
    @Test
    public void testIsSubsetOfProperSubset() {
        assertTrue(set(1, 2).isSubsetOf(set(1, 2, 3)));
    }

    /**
     * Verify a set with an element missing from the other set is not a subset.
     */
    @Test
    public void testIsSubsetOfNotSubset() {
        assertFalse(set(1, 4).isSubsetOf(set(1, 2, 3)));
    }

    /**
     * Verify equal sets are subsets of each other.
     */
    @Test
    public void testIsSubsetOfEqualSets() {
        assertTrue(set(1, 2).isSubsetOf(set(2, 1)));
        assertTrue(set(2, 1).isSubsetOf(set(1, 2)));
    }

    /**
     * Verify the empty set is a subset of a nonempty set, but not vice versa.
     */
    @Test
    public void testIsSubsetOfEmptyCases() {
        assertTrue(new IntegerSet().isSubsetOf(set(1)));
        assertFalse(set(1).isSubsetOf(new IntegerSet()));
    }

    //isDisjoint()

    /**
     * Verify disjoint sets return true.
     */
    @Test
    public void testIsDisjointNoOverlap() {
        assertTrue(set(1, 2).isDisjoint(set(3, 4)));
    }

    /**
     * Verify overlapping sets return false.
     */
    @Test
    public void testIsDisjointOverlap() {
        assertFalse(set(1, 2).isDisjoint(set(2, 4)));
    }

    /**
     * Verify disjointness with an empty set and with the same nonempty object.
     */
    @Test
    public void testIsDisjointEmptyAndSameOperand() {
        assertTrue(new IntegerSet().isDisjoint(set(1)));
        assertFalse(set(1).isDisjoint(set(1)));
    }

    // ===== symmetricDiff() =====

    /**
     * Verify symmetric difference contains elements appearing in exactly one set.
     */
    @Test
    public void testSymmetricDiffPartiallyOverlappingSets() {
        IntegerSet a = set(-3, 0, 8, 15);
        IntegerSet b = set(-3, 8, 11, 22);
        assertEquals("[0, 11, 15, 22]", a.symmetricDiff(b).toString());
    }

    /**
     * Verify symmetric difference of identical sets is empty.
     */
    @Test
    public void testSymmetricDiffIdenticalSets() {
        IntegerSet s = set(1, 2);
        assertEquals("[]", s.symmetricDiff(s).toString());
    }

    /**
     * Verify behavior with an empty set and with disjoint sets.
     */
    @Test
    public void testSymmetricDiffEmptyAndDisjointSets() {
        assertEquals("[2, 3]", new IntegerSet().symmetricDiff(set(2, 3)).toString());
        assertEquals("[1, 2]", set(1).symmetricDiff(set(2)).toString());
    }

    /**
     * Modify the result and verify both input sets remain unchanged.
     */
    @Test
    public void testSymmetricDiffIndependentResult() {
        IntegerSet a = set(1, 2);
        IntegerSet b = set(2, 3);
        IntegerSet r = a.symmetricDiff(b);
        r.remove(1);
        assertEquals("[1, 2]", a.toString());
        assertEquals("[2, 3]", b.toString());
    }

    //isEmpty() 

    /**
     * Verify a newly constructed set is empty.
     */
    @Test
    public void testIsEmptyNewSet() {
        assertTrue(new IntegerSet().isEmpty());
    }

    /**
     * Verify a set with an element is not empty.
     */
    @Test
    public void testIsEmptyPopulatedSet() {
        assertFalse(set(0).isEmpty());
    }

    /**
     * Clear a populated set and verify it is empty.
     */
    @Test
    public void testIsEmptyAfterClear() {
        IntegerSet s = set(1);
        s.clear();
        assertTrue(s.isEmpty());
    }

    //toString()

    /**
     * Verify elements appear in ascending numeric order regardless of insertion order.
     */
    @Test
    public void testToStringAscendingOrder() {
        IntegerSet s = set(8, -3, 15, 0);
        assertEquals("[-3, 0, 8, 15]", s.toString());
    }

    /**
     * Verify an empty set formats as [].
     */
    @Test
    public void testToStringEmptyFormatting() {
        assertEquals("[]", new IntegerSet().toString());
    }

    /**
     * Verify comma-space formatting, brackets, and duplicate suppression.
     */
    @Test
    public void testToStringExactSpacingAndDuplicates() {
        IntegerSet s = set(2, 1, 2, 3);
        assertEquals("[1, 2, 3]", s.toString());
    }
}
