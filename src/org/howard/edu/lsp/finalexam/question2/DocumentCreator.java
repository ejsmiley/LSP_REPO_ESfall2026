package org.howard.edu.lsp.finalexam.question2;

/**
 * Abstract creator in the Factory Method pattern. Subclasses decide which
 * concrete {@link Document} to create.
 */
public abstract class DocumentCreator {

    /**
     * Factory method: creates the concrete document for this creator.
     *
     * @return a new document
     */
    public abstract Document createDocument();

    /**
     * Generates a document and records it in the shared registry.
     *
     * @return the generation message
     */
    public String generate() {
        Document document = createDocument();
        DocumentRegistry.getInstance().recordDocument();
        return document.getMessage();
    }
}