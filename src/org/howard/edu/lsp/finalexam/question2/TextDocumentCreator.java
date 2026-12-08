package org.howard.edu.lsp.finalexam.question2;

/**
 * Creates Text documents.
 */
public class TextDocumentCreator extends DocumentCreator {

    /**
     * Creates a Text document.
     *
     * @return a Text document
     */
    @Override
    public Document createDocument() {
        return new Document("Generating Text document");
    }
}