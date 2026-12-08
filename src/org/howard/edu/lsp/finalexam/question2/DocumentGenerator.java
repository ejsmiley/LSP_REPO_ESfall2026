package org.howard.edu.lsp.finalexam.question2;

/**
 * Generates documents by delegating to a {@link DocumentCreator} and
 * reports the application-wide count from the shared registry.
 */
public class DocumentGenerator {

    private final DocumentCreator creator;

    /**
     * Creates a generator that uses the given creator.
     *
     * @param creator the document creator to use
     */
    public DocumentGenerator(DocumentCreator creator) {
        this.creator = creator;
    }

    /**
     * Generates a document using the configured creator.
     *
     * @return the generation message
     */
    public String generate() {
        return creator.generate();
    }

    /**
     * Returns the application-wide document count.
     *
     * @return total documents generated across all generators
     */
    public int getDocumentCount() {
        return DocumentRegistry.getInstance().getDocumentCount();
    }
}