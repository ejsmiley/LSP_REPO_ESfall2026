package org.howard.edu.lsp.finalexam.question2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for document generation and the shared registry.
 * The registry is a singleton, so state persists across tests; the count
 * test therefore checks the difference, not an absolute value.
 */
public class DocumentGeneratorTest {

    /** Verifies generating PDF produces the expected message. */
    @Test
    void testPDFGeneration() {
        DocumentGenerator generator = new DocumentGenerator(new PdfDocumentCreator());
        String result = generator.generate();
        assertEquals("Generating PDF document", result);
    }

    /** Verifies generating Word produces the expected message. */
    @Test
    void testWordGeneration() {
        DocumentGenerator generator = new DocumentGenerator(new WordDocumentCreator());
        String result = generator.generate();
        assertEquals("Generating Word document", result);
    }

    /** Verifies generating Text produces the expected message. */
    @Test
    void testTextGeneration() {
        DocumentGenerator generator = new DocumentGenerator(new TextDocumentCreator());
        String result = generator.generate();
        assertEquals("Generating Text document", result);
    }

    /** Verifies repeated requests for the registry return the same object. */
    @Test
    void testSharedRegistryIdentity() {
        DocumentRegistry registry1 = DocumentRegistry.getInstance();
        DocumentRegistry registry2 = DocumentRegistry.getInstance();
        assertNotNull(registry1);
        assertSame(registry1, registry2);
    }

    /** Verifies three documents through different generators increment
     * the shared count by exactly three. Do not assume initial count zero. */
    @Test
    void testApplicationWideDocumentCount() {
        int initialCount = DocumentRegistry.getInstance().getDocumentCount();

        DocumentGenerator generator1 = new DocumentGenerator(new PdfDocumentCreator());
        DocumentGenerator generator2 = new DocumentGenerator(new WordDocumentCreator());
        DocumentGenerator generator3 = new DocumentGenerator(new TextDocumentCreator());

        generator1.generate();
        generator2.generate();
        generator3.generate();

        int finalCount = DocumentRegistry.getInstance().getDocumentCount();
        assertEquals(3, finalCount - initialCount);
    }
}