package org.howard.edu.lsp.finalexam.question2;

/**
 * Creates PDF documents.
 */
public class PdfDocumentCreator extends DocumentCreator {

    /**
     * Creates a PDF document.
     *
     * @return a PDF document
     */
    @Override
    public Document createDocument() {
        return new Document("Generating PDF document");
    }
}