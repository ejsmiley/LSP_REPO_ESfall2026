package org.howard.edu.lsp.finalexam.question2;

/**
 * Creates Word documents.
 */
public class WordDocumentCreator extends DocumentCreator {

    /**
     * Creates a Word document.
     *
     * @return a Word document
     */
    @Override
    public Document createDocument() {
        return new Document("Generating Word document");
    }
}