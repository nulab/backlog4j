package com.nulabinc.backlog4j;

/** The document and outcome of a Markdown content update. */
public interface UpdateDocumentContentResponse extends UpdatedDocument {

    /** @return the reason the content was not updated, such as NO_CHANGE, or null on update */
    String getCode();

    /** @return true if {@link #getPlain()} contains fallback text unsuitable for a Markdown update */
    boolean isMarkdownFallback();
}
