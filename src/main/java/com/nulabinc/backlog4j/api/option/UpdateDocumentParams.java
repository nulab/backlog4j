package com.nulabinc.backlog4j.api.option;

import com.nulabinc.backlog4j.http.NameValuePair;

import java.util.Objects;

/** Parameters for updating a document's title or emoji. */
public class UpdateDocumentParams extends PatchParams {

    private final String documentId;

    public UpdateDocumentParams(String documentId) {
        this.documentId = Objects.requireNonNull(documentId, "documentId");
    }

    public String getDocumentId() {
        return documentId;
    }

    /**
     * Sets the document title. Pass an empty string to clear it.
     * @param title the new title
     * @return this instance
     */
    public UpdateDocumentParams title(String title) {
        return setParameter("title", title);
    }

    /**
     * Sets the emoji before the title. Pass an empty string to remove it.
     * @param emoji a single emoji or an empty string
     * @return this instance
     */
    public UpdateDocumentParams emoji(String emoji) {
        return setParameter("emoji", emoji);
    }

    private UpdateDocumentParams setParameter(String name, String value) {
        Objects.requireNonNull(value, name);
        parameters.removeIf(parameter -> name.equals(parameter.getName()));
        parameters.add(new NameValuePair(name, value));
        return this;
    }
}
