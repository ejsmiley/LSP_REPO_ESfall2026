package src.org.howard.edu.lsp.finalexam.question2;

/**
 * Application-wide registry that counts generated documents.
 * Implemented as a Singleton so every generator shares the same count.
 */
public class DocumentRegistry {

    private static final DocumentRegistry INSTANCE = new DocumentRegistry();

    private int documentCount = 0;

    /**
     * Private constructor prevents external instantiation.
     */
    private DocumentRegistry() {
        // singleton
    }

    /**
     * Returns the single shared registry instance.
     *
     * @return the application-wide registry
     */
    public static DocumentRegistry getInstance() {
        return INSTANCE;
    }

    /**
     * Records one successfully generated document.
     */
    public void recordDocument() {
        documentCount++;
    }

    /**
     * Returns the application-wide document count.
     *
     * @return total number of recorded documents
     */
    public int getDocumentCount() {
        return documentCount;
    }
}