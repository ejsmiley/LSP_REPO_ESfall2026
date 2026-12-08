package org.howard.edu.lsp.finalexam.question2;

/**
 * Represents a generated document. Generation is represented by a message
 * string; no actual files are produced.
 */
public class Document {

    private final String message;

    /**
     * Creates a document with the given generation message.
     *
     * @param message the generation message
     */
    public Document(String message) {
        this.message = message;
    }

    /**
     * Returns the generation message.
     *
     * @return the message
     */
    public String getMessage() {
        return message;
    }
}